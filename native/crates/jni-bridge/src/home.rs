use native_core::config::NativeConfig;

pub fn version() -> String {
    native_core::version()
}

pub fn device_fingerprint(input: &str) -> String {
    let config = NativeConfig::default();
    let mut hash: u64 = 1469598103934665603;
    for byte in input.bytes().chain(config.app_name.bytes()) {
        hash ^= byte as u64;
        hash = hash.wrapping_mul(1099511628211);
    }
    format!("{hash:016x}")
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn fingerprint_is_stable() {
        assert_eq!(device_fingerprint("abc"), device_fingerprint("abc"));
    }
}
