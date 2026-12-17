pub mod config;
pub mod error;

pub use error::NativeError;

pub const NATIVE_VERSION: &str = env!("CARGO_PKG_VERSION");

pub fn version() -> String {
    NATIVE_VERSION.to_string()
}
