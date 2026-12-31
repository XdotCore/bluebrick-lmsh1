mod Lego::Events

class IEventListener {
    fields [
        0x0 = _: ptr void,
        0x4 = _: ptr void,
    ]
    bases [
        0x0 = self {
            vtable = 0xD67224
            virtuals [
                0 = 0x768800 = IEventListener_dtor: fn () -> void,
                1 = 0x023090 = RecieveEvent: fn (event: ptr Event, data: ptr NuEventData) -> void,
                2 = 0x0041B0 = _: fn (unk: ptr void) -> bool,
            ]
        }
    ]
}