use bluebrick::{bluebrick_library, log};
use bluebrick::dear_imgui_rs::Ui;
use bluebrick::subbrick::{Library, SubBrick};
use bluebrick::logger::{HasLogger};

#[bluebrick_library("Lego Marvel Superheroes", "X.Core")]
struct LMSH1;

impl LMSH1 {}

impl Library for LMSH1 {}

impl SubBrick for LMSH1 {
    fn new() -> Self {
        Self {}
    }

    fn init(&mut self) {
        log!("Hello LMSH1!");
    }

    fn enable(&mut self) -> bool {
        log!("enabled");
        true
    }

    fn disable(&mut self) -> bool {
        log!("disabled");
        true
    }

    fn draw(&mut self, ui: &Ui) {
        ui.window("LMSH1").build(|| {
            ui.text_colored([1.0, 0.0, 0.0, 1.0], "Hello World!");
        });
    }
}
