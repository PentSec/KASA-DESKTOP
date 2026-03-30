import subprocess
import threading
import time
import json
import base64
import urllib.parse
import urllib3
import requests
import ssl
from requests.adapters import HTTPAdapter
from urllib3.util.ssl_ import create_urllib3_context
from pynput import keyboard
import yaml
from urllib.parse import quote

urllib3.disable_warnings(urllib3.exceptions.InsecureRequestWarning)

# =====================
# CONFIG
# =====================

with open("config.yaml", "r") as f:
    config = yaml.safe_load(f)

cam = config["camera"]
stream = config["stream"]
command = config["command"]

IP = cam["ip"]
USER = cam["user"]
PASS = cam["password"]

AUTH = (USER, PASS)

# encode user for URL (e.g. if it contains @)
encoded_user = quote(USER)

STREAM_URL = (
    f"https://{encoded_user}:{PASS}@{IP}:{stream['port']}"
    f"{stream['path']}?"
    f"video={stream['params']['video']}&"
    f"audio={stream['params']['audio']}&"
    f"resolution={stream['params']['resolution']}"
)

COMMAND_URL = f"https://{IP}:{command['port']}{command['path']}"


# =====================
# ENCRYPTS (APK)
# TPClientUtils.encode() -> base64 -> url encode
# key = -85 = 0xAB
# =====================
def tp_encode(data: bytes) -> bytes:
    key = 0xAB
    result = bytearray()
    for b in data:
        key = (key ^ b) & 0xFF
        result.append(key)
    return bytes(result)


def build_payload(command: dict) -> str:
    json_str = json.dumps(command, separators=(",", ":"))
    encrypted = tp_encode(json_str.encode())
    b64 = base64.b64encode(encrypted).decode()
    return "content=" + urllib.parse.quote(b64)


# =====================
# SSL LEGACY (APK)
# =====================
class LegacySSLAdapter(HTTPAdapter):
    def init_poolmanager(self, *args, **kwargs):
        ctx = create_urllib3_context()
        ctx.check_hostname = False
        ctx.verify_mode = ssl.CERT_NONE
        try:
            ctx.set_ciphers("DEFAULT@SECLEVEL=1")
        except:
            ctx.set_ciphers("DEFAULT")
        kwargs["ssl_context"] = ctx
        return super().init_poolmanager(*args, **kwargs)


session = requests.Session()
session.mount("https://", LegacySSLAdapter())


# =====================
# PTZ (APK)
# =====================
def tp_decode(data: bytes) -> bytes:
    key = 0xAB
    result = bytearray()
    for b in data:
        result.append((key ^ b) & 0xFF)
        key = b
    return bytes(result)


def send_ptz(direction=None, stop=False):
    """Sends a PTZ command to the camera.

    According to the APK, the command structure is:
    - Move: {"smartlife.cam.ipcamera.ptz": {"set_move": {"direction": "top", "speed": 1}}}
    - Stop: {"smartlife.cam.ipcamera.ptz": {"set_stop": {}}}

    Valid directions: top, bottom, left, right, "top left", "top right", "bottom left", "bottom right"
    """
    if stop:
        command = {"smartlife.cam.ipcamera.ptz": {"set_stop": {}}}
    else:
        command = {
            "smartlife.cam.ipcamera.ptz": {
                "set_move": {"direction": direction, "speed": 1}
            }
        }

    payload = build_payload(command)

    try:
        resp = session.post(
            COMMAND_URL,
            auth=AUTH,
            data=payload,
            headers={"Content-Type": "application/x-www-form-urlencoded"},
            verify=False,
            timeout=3,
        )
        # Decrypt response
        raw = resp.content
        decrypted = tp_decode(base64.b64decode(raw))
        result = json.loads(decrypted.decode())
        print(f"PTZ {'stop' if stop else direction}: {result}")
        return result
    except Exception as e:
        print(f"PTZ error: {e}")
        return {}


# =====================
# state (PTZ + movement)
# =====================
# Rate limiting basado en el APK: 600ms para local, 250ms para cloud
MIN_COMMAND_INTERVAL = 0.6  # seconds between commands


class State:
    running = True
    # We use "up"/"down" internally and convert to "top"/"bottom" when sending.
    keys = {"up": False, "down": False, "left": False, "right": False}
    current = None
    last_command_time = 0
    lock = threading.Lock()


state = State()


def get_direction():
    """Calculates the direction based on the pressed keys.
    The camera supports diagonal directions by combining horizontal and vertical inputs.
    Valid directions according to the APK: top, bottom, left, right, "top left", "top right", "bottom left", "bottom right".
    """
    horizontal = None
    vertical = None

    if state.keys["left"]:
        horizontal = "left"
    elif state.keys["right"]:
        horizontal = "right"

    if state.keys["up"]:
        vertical = "top"
    elif state.keys["down"]:
        vertical = "bottom"

    # Combine for diagonal directions (APK format: "top left", "bottom right", etc)
    if horizontal and vertical:
        return f"{vertical} {horizontal}"  # ej: "top left"
    elif vertical:
        return vertical  # "top" o "bottom"
    elif horizontal:
        return horizontal  # "left" o "right"
    return None


def movement_loop():
    """Main movement loop with rate limiting.

    The APK implements a 600ms rate limit for local commands.
    This prevents the camera from becoming overloaded and disconnecting the stream.
    """
    while state.running:
        current_time = time.time()

        with state.lock:
            direction = get_direction()

            # Only send command if direction changed AND minimum interval passed
            if direction != state.current:
                # Check rate limiting
                time_since_last = current_time - state.last_command_time

                if time_since_last >= MIN_COMMAND_INTERVAL:
                    if direction:
                        send_ptz(direction=direction)
                    else:
                        send_ptz(stop=True)
                    state.current = direction
                    state.last_command_time = current_time

        time.sleep(0.1)  # Check more frequently but send with rate limiting


# =====================
# keyboard control
# =====================
#
KEY_MAP = {
    keyboard.Key.up: "up",
    keyboard.Key.down: "down",
    keyboard.Key.left: "left",
    keyboard.Key.right: "right",
}
CHAR_MAP = {
    "w": "up",
    "W": "up",
    "s": "down",
    "S": "down",
    "a": "left",
    "A": "left",
    "d": "right",
    "D": "right",
}


def on_press(key):
    d = KEY_MAP.get(key)
    if not d:
        try:
            d = CHAR_MAP.get(key.char)
        except:
            pass
    if d:
        with state.lock:
            state.keys[d] = True
    try:
        if key == keyboard.Key.esc or key.char in ("q", "Q"):
            state.running = False
            return False
    except:
        pass


def on_release(key):
    d = KEY_MAP.get(key)
    if not d:
        try:
            d = CHAR_MAP.get(key.char)
        except:
            pass
    if d:
        with state.lock:
            state.keys[d] = False


# =====================
# MAIN
# =====================
def main():
    print("=" * 50)
    print("     Kasa KC411S - 1080P + PTZ")
    print("=" * 50)
    print("  W/↑  Arriba    S/↓  Abajo")
    print("  A/←  Izquierda D/→  Derecha")
    print("  Q/ESC Salir")
    print("=" * 50)

    threading.Thread(target=movement_loop, daemon=True).start()
    listener = keyboard.Listener(on_press=on_press, on_release=on_release)
    listener.start()

    process = subprocess.Popen(
        [
            "ffplay",
            "-f",
            "h264",
            "-window_title",
            "Kasa KC411S - 1080P",
            "-x",
            "1280",
            "-y",
            "720",
            "-fflags",
            "nobuffer+discardcorrupt",
            "-flags",
            "low_delay",
            "-framedrop",
            "-infbuf",
            "-i",
            STREAM_URL,
        ]
    )

    while state.running and process.poll() is None:
        time.sleep(0.3)

    state.running = False
    send_ptz(stop=True)
    try:
        process.terminate()
    except:
        pass
    listener.stop()
    print("Hasta luego!")


if __name__ == "__main__":
    main()
