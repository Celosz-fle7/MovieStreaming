pub fn metadata_header(path: &str) -> String {
    match media_utils::extract_metadata_header(path) {
        Ok(meta) => format!(
            "{{\"path\":\"{}\",\"container\":\"{}\"}}",
            meta.path, meta.container
        ),
        Err(err) => format!("{{\"error\":\"{}\"}}", err),
    }
}
