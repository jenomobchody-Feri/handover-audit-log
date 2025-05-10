# Car rental handover (audit trail)

_Working notes for a small project. Usable as a starting point; not hardened for production._

## Where it is at

Logs every decision for the drivers to an append-only file, with no images, and can purge by age. The use case I had in mind: at handover the desk compares the person collecting the car with the booking photo.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

## What I learned

- The log is private to the app, but it is still personal data. Treat retention as a requirement.
- Writes are synchronised so two decisions cannot interleave a line.
- Rotation keeps one previous file. Ship it elsewhere if you need longer history.
- Sunglasses on the forecourt are a classic failure. Ask people to take them off before the capture, not after the miss.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.82 match, 0.55 liveness) are a first guess, not a measurement.

## Next

- [x] Append-only JSON-lines decision log
- [ ] Daily summary screen
- [ ] Share the log as a file
- [ ] Hash-chain entries so tampering shows up
- [ ] Configurable retention in settings

## Running it

The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`. Sync Gradle in Android Studio (JDK 17). Run it on a real arm64 phone. The emulator camera is not good enough for liveness. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## See also

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
