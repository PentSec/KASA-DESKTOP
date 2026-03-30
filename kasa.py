import subprocess
import threading
import queue
import time
import json
import base64
import urllib.parse
import urllib3
import requests
import ssl
import numpy as np
from requests.adapters import HTTPAdapter
from urllib3.util.ssl_ import create_urllib3_context
from pynput import keyboard
import yaml

try:
    import audioop
except ImportError:
    try:
        import audioop_lts as audioop
    except ImportError:
        audioop = None

try:
    import sounddevice as sd

    AUDIO_AVAILABLE = True
except ImportError:
    AUDIO_AVAILABLE = False
    print("ALERT: pip install sounddevice   (for audio)")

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
AUTH_B64 = base64.b64encode(f"{USER}:{PASS}".encode()).decode()

MPV_PATH = stream["mpv_path"]

# Stream URL — auth via requests, NOT embedded in URL (avoids bug with @ in email)
STREAM_URL = (
    f"https://{IP}:{stream['port']}{stream['path']}"
    f"?video={stream['params']['video']}"
    f"&audio={stream['params']['audio']}"
    f"&resolution={stream['params']['resolution']}"
)
COMMAND_URL = f"https://{IP}:{command['port']}{command['path']}"
SPEAKER_URL = f"https://{IP}:18443/https/speaker/audio/g711block"

STREAM_BOUNDARY = "data-boundary--"
AUDIO_BOUNDARY = "audio-boundary--"
SAMPLE_RATE = 8000
CHUNK_SAMPLES = 160  # 20ms

print(f"Stream URL  : {STREAM_URL}")
print(f"Command URL : {COMMAND_URL}")
print(f"Speaker URL : {SPEAKER_URL}")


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
# ENCRYPTS (APK)
# =====================
def tp_encode(data: bytes) -> bytes:
    key = 0xAB
    result = bytearray()
    for b in data:
        key = (key ^ b) & 0xFF
        result.append(key)
    return bytes(result)


def tp_decode(data: bytes) -> bytes:
    key = 0xAB
    result = bytearray()
    for b in data:
        result.append((key ^ b) & 0xFF)
        key = b
    return bytes(result)


def build_payload(cmd: dict) -> str:
    json_str = json.dumps(cmd, separators=(",", ":"))
    encrypted = tp_encode(json_str.encode())
    b64 = base64.b64encode(encrypted).decode()
    return "content=" + urllib.parse.quote(b64)


# =====================
# PTZ
# =====================
def send_ptz(direction=None, stop=False):
    cmd = (
        {"smartlife.cam.ipcamera.ptz": {"set_stop": {}}}
        if stop
        else {
            "smartlife.cam.ipcamera.ptz": {
                "set_move": {"direction": direction, "speed": 1}
            }
        }
    )
    payload = build_payload(cmd)
    try:
        resp = session.post(
            COMMAND_URL,
            auth=AUTH,
            data=payload,
            headers={"Content-Type": "application/x-www-form-urlencoded"},
            verify=False,
            timeout=3,
        )
        result = json.loads(tp_decode(base64.b64decode(resp.content)).decode())
        print(f"PTZ {'stop' if stop else direction}: {result}")
        return result
    except Exception as e:
        print(f"PTZ error: {e}")
        return {}


# =====================
# MULTIPART DEMUXER
# Parses the multipart stream and separates video and audio into queues
# =====================
def ulaw_to_pcm16(data: bytes) -> np.ndarray:
    """Converts G711 µ-law bytes to int16 PCM array."""
    if audioop:
        pcm = audioop.ulaw2lin(data, 2)
        return np.frombuffer(pcm, dtype=np.int16)
    else:
        # Fallback pure numpy — µ-law decoding table
        ULAW_TABLE = np.array(
            [
                -32124,
                -31100,
                -30076,
                -29052,
                -28028,
                -27004,
                -25980,
                -24956,
                -23932,
                -22908,
                -21884,
                -20860,
                -19836,
                -18812,
                -17788,
                -16764,
                -15996,
                -15484,
                -14972,
                -14460,
                -13948,
                -13436,
                -12924,
                -12412,
                -11900,
                -11388,
                -10876,
                -10364,
                -9852,
                -9340,
                -8828,
                -8316,
                -7932,
                -7676,
                -7420,
                -7164,
                -6908,
                -6652,
                -6396,
                -6140,
                -5884,
                -5628,
                -5372,
                -5116,
                -4860,
                -4604,
                -4348,
                -4092,
                -3900,
                -3772,
                -3644,
                -3516,
                -3388,
                -3260,
                -3132,
                -3004,
                -2876,
                -2748,
                -2620,
                -2492,
                -2364,
                -2236,
                -2108,
                -1980,
                -1884,
                -1820,
                -1756,
                -1692,
                -1628,
                -1564,
                -1500,
                -1436,
                -1372,
                -1308,
                -1244,
                -1180,
                -1116,
                -1052,
                -988,
                -924,
                -876,
                -844,
                -812,
                -780,
                -748,
                -716,
                -684,
                -652,
                -620,
                -588,
                -556,
                -524,
                -492,
                -460,
                -428,
                -396,
                -372,
                -356,
                -340,
                -324,
                -308,
                -292,
                -276,
                -260,
                -244,
                -228,
                -212,
                -196,
                -180,
                -164,
                -148,
                -132,
                -120,
                -112,
                -104,
                -96,
                -88,
                -80,
                -72,
                -64,
                -56,
                -48,
                -40,
                -32,
                -24,
                -16,
                -8,
                0,
                32124,
                31100,
                30076,
                29052,
                28028,
                27004,
                25980,
                24956,
                23932,
                22908,
                21884,
                20860,
                19836,
                18812,
                17788,
                16764,
                15996,
                15484,
                14972,
                14460,
                13948,
                13436,
                12924,
                12412,
                11900,
                11388,
                10876,
                10364,
                9852,
                9340,
                8828,
                8316,
                7932,
                7676,
                7420,
                7164,
                6908,
                6652,
                6396,
                6140,
                5884,
                5628,
                5372,
                5116,
                4860,
                4604,
                4348,
                4092,
                3900,
                3772,
                3644,
                3516,
                3388,
                3260,
                3132,
                3004,
                2876,
                2748,
                2620,
                2492,
                2364,
                2236,
                2108,
                1980,
                1884,
                1820,
                1756,
                1692,
                1628,
                1564,
                1500,
                1436,
                1372,
                1308,
                1244,
                1180,
                1116,
                1052,
                988,
                924,
                876,
                844,
                812,
                780,
                748,
                716,
                684,
                652,
                620,
                588,
                556,
                524,
                492,
                460,
                428,
                396,
                372,
                356,
                340,
                324,
                308,
                292,
                276,
                260,
                244,
                228,
                212,
                196,
                180,
                164,
                148,
                132,
                120,
                112,
                104,
                96,
                88,
                80,
                72,
                64,
                56,
                48,
                40,
                32,
                24,
                16,
                8,
                0,
            ],
            dtype=np.int16,
        )
        indices = np.frombuffer(data, dtype=np.uint8)
        return ULAW_TABLE[indices]


def stream_demuxer(
    video_queue: queue.Queue, audio_queue: queue.Queue, stop_event: threading.Event
):
    """
    Connect to the stream, parse the multipart, and route:
    video/x-h264 -> video_queue
    audio/g711u -> audio_queue
    """
    boundary = f"--{STREAM_BOUNDARY}".encode()

    while not stop_event.is_set():
        try:
            resp = session.get(
                STREAM_URL,
                auth=AUTH,
                verify=False,
                stream=True,
                timeout=10,
            )
            if resp.status_code != 200:
                print(f"Stream error {resp.status_code}, reintentando...")
                time.sleep(2)
                continue

            print("Stream conectado.")
            buf = b""

            for chunk in resp.iter_content(chunk_size=8192):
                if stop_event.is_set():
                    break
                buf += chunk

                # Process complete parts (between two boundaries)
                while True:
                    b1 = buf.find(boundary)
                    if b1 == -1:
                        break
                    b2 = buf.find(boundary, b1 + len(boundary))
                    if b2 == -1:
                        break

                    part = buf[b1 + len(boundary) : b2]
                    buf = buf[b2:]

                    # Separate headers from body
                    sep = part.find(b"\r\n\r\n")
                    if sep == -1:
                        continue
                    headers_raw = part[:sep].decode(errors="ignore")
                    body = part[sep + 4 :]
                    if body.endswith(b"\r\n"):
                        body = body[:-2]
                    if not body:
                        continue

                    if "video/x-h264" in headers_raw:
                        try:
                            video_queue.put_nowait(body)
                        except queue.Full:
                            pass
                    elif "audio/g711" in headers_raw:
                        try:
                            audio_queue.put_nowait(body)
                        except queue.Full:
                            pass

        except Exception as e:
            if not stop_event.is_set():
                print(f"Stream caído: {e}, reconectando en 2s...")
                time.sleep(2)


def video_writer(video_queue: queue.Queue, mpv_stdin, stop_event: threading.Event):
    """Writes H264 chunks to mpv's stdin."""
    while not stop_event.is_set():
        try:
            chunk = video_queue.get(timeout=0.5)
            mpv_stdin.write(chunk)
            mpv_stdin.flush()
        except queue.Empty:
            continue
        except Exception as e:
            if not stop_event.is_set():
                print(f"Video writer error: {e}")
            break


def audio_player(audio_queue: queue.Queue, stop_event: threading.Event):
    """Decodes G711µ and plays back through speakers with sounddevice."""
    if not AUDIO_AVAILABLE:
        return
    try:
        with sd.OutputStream(samplerate=SAMPLE_RATE, channels=1, dtype="int16") as out:
            print("Audio output abierto.")
            while not stop_event.is_set():
                try:
                    g711_data = audio_queue.get(timeout=0.5)
                    pcm = ulaw_to_pcm16(g711_data)
                    out.write(pcm)
                except queue.Empty:
                    continue
    except Exception as e:
        print(f"Audio player error: {e}")


# =====================
# AUDIO — SEND (push-to-talk)
# =====================
class AudioState:
    talking = False
    stop_event = threading.Event()
    thread = None
    lock = threading.Lock()


audio_state = AudioState()


def pcm16_to_ulaw(pcm_bytes: bytes) -> bytes:
    if audioop:
        return audioop.lin2ulaw(pcm_bytes, 2)
    # Fallback numpy
    samples = np.frombuffer(pcm_bytes, dtype=np.int16).astype(np.float32) / 32768.0
    sign = np.sign(samples)
    mag = np.abs(samples).clip(0, 1)
    ulaw = sign * np.log1p(255 * mag) / np.log1p(255)
    return ((ulaw + 1) / 2 * 255).clip(0, 255).astype(np.uint8).tobytes()


def mic_chunk_generator(stop_event: threading.Event):
    try:
        with sd.InputStream(
            samplerate=SAMPLE_RATE, channels=1, dtype="int16", blocksize=CHUNK_SAMPLES
        ) as mic:
            print("Micrófono abierto — hablando...")
            while not stop_event.is_set():
                pcm_data, _ = mic.read(CHUNK_SAMPLES)
                gain = 8.0
                pcm_amplified = pcm_data.astype(np.float32) * gain
                pcm_amplified = np.clip(pcm_amplified, -32768, 32767).astype(np.int16)
                g711 = pcm16_to_ulaw(pcm_amplified.tobytes())
                header = (
                    f"--{AUDIO_BOUNDARY}\r\n"
                    f"Content-Type: audio/basic\r\n"
                    f"Content-Length: {len(g711)}\r\n\r\n"
                ).encode()
                yield header + g711 + b"\r\n"
    except Exception as e:
        print(f"Mic error: {e}")


def talk_thread(stop_event: threading.Event):
    try:
        session.post(
            SPEAKER_URL,
            data=mic_chunk_generator(stop_event),
            headers={
                "Content-Type": f"multipart/x-mixed-replace;boundary={AUDIO_BOUNDARY}",
                "X-APP-ID": "SASDFJKLWEIO12378945",
                "Host": f"{IP}:18443",
                "Authorization": f"Basic {AUTH_B64}",
            },
            verify=False,
            timeout=None,
            stream=True,
        )
    except Exception as e:
        if not stop_event.is_set():
            print(f"Speaker error: {e}")


def start_talking():
    if not AUDIO_AVAILABLE:
        return
    with audio_state.lock:
        if audio_state.talking:
            return
        audio_state.talking = True
        audio_state.stop_event.clear()
        audio_state.thread = threading.Thread(
            target=talk_thread, args=(audio_state.stop_event,), daemon=True
        )
        audio_state.thread.start()


def stop_talking():
    with audio_state.lock:
        if not audio_state.talking:
            return
        audio_state.talking = False
        audio_state.stop_event.set()
    print("Micrófono cerrado.")


# =====================
# STATE — PTZ
# =====================
MIN_COMMAND_INTERVAL = 2.0


class State:
    running = True
    keys = {"up": False, "down": False, "left": False, "right": False}
    current = None
    last_command_time = 0
    lock = threading.Lock()


state = State()


def get_direction():
    h, v = None, None
    if state.keys["left"]:
        h = "left"
    elif state.keys["right"]:
        h = "right"
    if state.keys["up"]:
        v = "top"
    elif state.keys["down"]:
        v = "bottom"
    if h and v:
        return f"{v} {h}"
    return v or h or None


def movement_loop():
    while state.running:
        now = time.time()
        with state.lock:
            direction = get_direction()
            if direction != state.current:
                if now - state.last_command_time >= MIN_COMMAND_INTERVAL:
                    send_ptz(direction=direction) if direction else send_ptz(stop=True)
                    state.current = direction
                    state.last_command_time = now
        time.sleep(0.05)


# =====================
# KEYBOARD
# =====================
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
TALK_KEYS = {"t", "T"}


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
        if key.char in TALK_KEYS:
            start_talking()
        if key.char in ("q", "Q"):
            state.running = False
            return False
    except:
        pass
    if key == keyboard.Key.esc:
        state.running = False
        return False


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
    try:
        if key.char in TALK_KEYS:
            stop_talking()
    except:
        pass


# =====================
# MAIN
# =====================
def main():
    print("=" * 50)
    print("     Kasa KC411S - 1080P + PTZ + Audio")
    print("=" * 50)
    print("  W/↑  Arriba      S/↓  Abajo")
    print("  A/←  Izquierda   D/→  Derecha")
    print("  T    Hablar (mantener presionado)")
    print("  Q/ESC Salir")
    print("=" * 50)

    stop_event = threading.Event()
    video_queue = queue.Queue(maxsize=30)
    audio_queue = queue.Queue(maxsize=100)

    # Launch mpv reading H264 from stdin
    process = subprocess.Popen(
        [
            MPV_PATH,
            "--no-input-default-bindings",
            "--no-input-vo-keyboard",
            "--no-osc",
            "--no-audio",
            "--title=Kasa KC411S",
            "--demuxer-lavf-format=h264",
            "--cache=no",
            "--profile=low-latency",
            "--geometry=1280x720",
            "--no-resume-playback",
            "-",
        ],
        stdin=subprocess.PIPE,
        stderr=subprocess.DEVNULL,
    )

    # Hilos
    threading.Thread(
        target=stream_demuxer, args=(video_queue, audio_queue, stop_event), daemon=True
    ).start()
    threading.Thread(
        target=video_writer, args=(video_queue, process.stdin, stop_event), daemon=True
    ).start()
    threading.Thread(
        target=audio_player, args=(audio_queue, stop_event), daemon=True
    ).start()
    threading.Thread(target=movement_loop, daemon=True).start()

    listener = keyboard.Listener(on_press=on_press, on_release=on_release)
    listener.start()

    try:
        while state.running and process.poll() is None:
            time.sleep(0.3)
    except KeyboardInterrupt:
        pass

    print("Cerrando...")
    state.running = False
    stop_event.set()
    stop_talking()
    send_ptz(stop=True)
    try:
        process.stdin.close()
    except:
        pass
    try:
        process.terminate()
    except:
        pass
    listener.stop()
    print("Hasta luego!")


if __name__ == "__main__":
    main()
