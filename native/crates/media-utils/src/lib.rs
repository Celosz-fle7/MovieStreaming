pub mod metadata;

pub use metadata::{extract_metadata_header, MediaMetadata};

pub fn version() -> String {
    env!("CARGO_PKG_VERSION").to_string()
}
