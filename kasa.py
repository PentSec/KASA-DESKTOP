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
        # Descifrar respuesta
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
class State:
    running = True
    keys = {"up": False, "down": False, "left": False, "right": False}
    current = None
    lock = threading.Lock()


state = State()


def movement_loop():
    while state.running:
        with state.lock:
            direction = None
            if state.keys["left"]:
                direction = "left"
            elif state.keys["right"]:
                direction = "right"

            if direction != state.current:
                if direction:
                    send_ptz(direction=direction)
                else:
                    send_ptz(stop=True)
                state.current = direction
        time.sleep(0.5)


# =====================
# keyboard control (we have issues because cam work like a joystick)
# =====================
KEY_MAP = {
    keyboard.Key.up: "top",
    keyboard.Key.down: "bottom",
    keyboard.Key.left: "left",
    keyboard.Key.right: "right",
}
CHAR_MAP = {
    "w": "top",
    "W": "top",
    "s": "bottom",
    "S": "bottom",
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
