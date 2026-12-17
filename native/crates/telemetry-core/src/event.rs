#[derive(Debug, Clone, PartialEq, Eq)]
pub struct TelemetryEvent {
    pub name: String,
    pub payload: String,
}

pub fn process_event(
    name: &str,
    payload: &str,
) -> Result<TelemetryEvent, native_core::NativeError> {
    if name.trim().is_empty() {
        return Err(native_core::NativeError::InvalidInput(
            "event name cannot be empty".to_string(),
        ));
    }
    Ok(TelemetryEvent {
        name: name.to_string(),
        payload: payload.to_string(),
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn accepts_valid_event() {
        let event = process_event("playback_start", "{}").unwrap();
        assert_eq!(event.name, "playback_start");
    }

    #[test]
    fn rejects_empty_name() {
        assert!(process_event("", "{}").is_err());
    }
}
