mod Lego

class CSListLink<T> {
    fields = [
        0x0 = next: ptr T,
    ]
    implements = [
        NuEListNode<T>
    ]
}
