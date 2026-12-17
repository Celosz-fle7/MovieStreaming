#[derive(Debug, Clone)]
pub struct NativeConfig {
    pub app_name: String,
    pub telemetry_enabled: bool,
}

impl Default for NativeConfig {
    fn default() -> Self {
        Self {
            app_name: "StreamingVOD".to_string(),
            telemetry_enabled: true,
        }
    }
}
