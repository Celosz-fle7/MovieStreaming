pub fn process(name: &str, payload: &str) -> String {
    match telemetry_core::process_event(name, payload) {
        Ok(event) => format!(
            "{{\"name\":\"{}\",\"payload\":\"{}\"}}",
            event.name, event.payload
        ),
        Err(err) => format!("{{\"error\":\"{}\"}}", err),
    }
}
