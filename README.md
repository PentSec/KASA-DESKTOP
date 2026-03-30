# Kasa KC411S Desktop Controller

A Python-based desktop application to control the **Kasa KC411S** camera, replicate PTZ (pan-tilt-zoom) functionality, and stream video on a PC. The project is intended to bring the features of the Kasa mobile app to desktop, using the camera's local network interface.

---

## Project Description

The Kasa camera is designed to work with its official Android app. This project aims to reverse-engineer its API and allow:

- PTZ camera control (pan, tilt, zoom) via keyboard or programmatic commands.
- Real-time video streaming on a desktop application.
- Basic interaction with the camera using Python, including sending commands and receiving responses.

The app is **still in development** and is primarily intended for local network use.

---

## Current Bugs / Limitations

1. **Connection instability**
   - The camera connection often drops, especially when moving the camera (PTZ commands).
   - This is currently the most critical bug affecting usability.

2. **No audio support**
   - Although the camera has a built-in microphone, audio streaming is not yet implemented.

3. **Video stream re-encoding issues**
   - Sometimes the H.264 stream gets corrupted and requires FFmpeg re-encoding.

4. **Keyboard control limitations**
   - The PTZ control via keyboard can be laggy or inconsistent.

5. **Security / SSL warnings**
   - The camera uses self-signed certificates, so SSL verification is disabled (`verify=False`).
   - Only safe for local network usage.

---

## Goals

- Make the Kasa KC411S fully controllable from a desktop environment.
- Stabilize PTZ control without losing connection.
- Implement audio streaming support from the camera.
- Improve video decoding and streaming for smoother playback.
- Provide a clean and user-friendly interface for desktop users.
- Optionally, abstract camera configuration so multiple cameras can be handled easily.
- notifications on movements or events (e.g. motion detection)

---

We can try different programming languages ​​to make this possible; this is just the first test.

## Usage

1. Install dependencies:

```bash
pip install -r requirements.txt
```


## Configure your config.yaml with your camera credentials and settings.

Run the desktop app:
```bash
python kasa.py
```

Use arrow keys (Left / Right) or A / D to move the camera. Press Q or ESC to exit.

> [!IMPORTANT]
> Notes:
> This is experimental software and only intended for local networks.
> Android Kasa APK is required for reference; this project does not replace the official app.
> Some features like audio and full PTZ stability are still under development.

## Troubleshooting
```bash
[https @ 000001fa133e1b80] HTTP error 503 Service Unavailable
PTZ stop: {'smartlife.cam.ipcamera.ptz': {'set_stop': {'err_code': 0}}}
[https @ 000001fa133e1b80] HTTP error 503 Service Unavailable
ttps://email%40email.com:pw@10.10.10.114:19443/https/stream/mixed?video=h264&audio=g711&resolution=1080P: error while seeking
[h264 @ 000001fa133f85c0] missing picture in access unit with size 7162
[h264 @ 000001fa13400c40] No start code is found. sq=    0B
[h264 @ 000001fa13400c40] Error splitting the input into NAL units.
```
