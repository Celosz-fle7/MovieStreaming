use std::fmt;

#[derive(Debug, Clone)]
pub enum NativeError {
    InvalidInput(String),
    Internal(String),
}

impl fmt::Display for NativeError {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            NativeError::InvalidInput(msg) => write!(f, "invalid input: {msg}"),
            NativeError::Internal(msg) => write!(f, "internal error: {msg}"),
        }
    }
}

impl std::error::Error for NativeError {}
