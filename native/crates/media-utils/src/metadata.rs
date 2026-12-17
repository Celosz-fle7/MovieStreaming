#[derive(Debug, Clone, PartialEq, Eq)]
pub struct MediaMetadata {
    pub path: String,
    pub container: String,
}

pub fn extract_metadata_header(path: &str) -> Result<MediaMetadata, native_core::NativeError> {
    if path.trim().is_empty() {
        return Err(native_core::NativeError::InvalidInput(
            "path cannot be empty".to_string(),
        ));
    }
    let container = std::path::Path::new(path)
        .extension()
        .and_then(|ext| ext.to_str())
        .unwrap_or("unknown")
        .to_string();
    Ok(MediaMetadata {
        path: path.to_string(),
        container,
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn extracts_extension() {
        let meta = extract_metadata_header("movie.mp4").unwrap();
        assert_eq!(meta.container, "mp4");
    }
}
