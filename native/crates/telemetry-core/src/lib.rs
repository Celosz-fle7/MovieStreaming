pub mod event;

pub use event::{process_event, TelemetryEvent};

pub fn version() -> String {
    env!("CARGO_PKG_VERSION").to_string()
}
