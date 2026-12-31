mod Lego

class CSListLink<T> {
    size = 0x8
    fields [
        0x0 = next: ptr T,
    ]
    bases [
        0x0 = NuEListNode<T> {},
    ]
}
