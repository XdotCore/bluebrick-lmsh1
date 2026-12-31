mod Lego

globals {
    functions [
        0x185410 = RunGame: fn cdecl (cmd_line_arg_count: i32, cmd_line_args: ptr string) -> i32,
        0x7e1070 = AddToCoins: fn cdecl (coins: ptr u64, to_add: u64, mult: i32, round_to_10s: bool) -> void,
        0x2e2210 = CreateWindow: fn cdecl (hinstance: HINSTANCE, param_2: i32, icon: string) -> i32,
        // TODO: find which class this belongs to
        0x2e0760 = CreateAdditionalWindow: fn thiscall (this: ptr void, window_name: string, x: i32, y: i32, width: i32, height: i32) -> HWND,
    ]
}
