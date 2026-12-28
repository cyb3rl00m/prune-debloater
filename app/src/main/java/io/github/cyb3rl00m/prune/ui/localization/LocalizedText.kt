package io.github.cyb3rl00m.prune.ui.localization

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text as MaterialText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.TextUnit
import java.util.Locale
import io.github.cyb3rl00m.prune.R

private val russianStrings = mapOf(
    "Home" to R.string.nav_home,
    "Debloat" to R.string.nav_debloat,
    "Packages" to R.string.nav_packages,
    "Optimize" to R.string.nav_optimize,
    "Restore" to R.string.nav_restore,
    "On this device" to R.string.on_this_device,
    "Settings" to R.string.settings,
    "Language" to R.string.language,
    "System default" to R.string.language_system,
    "English" to R.string.language_english,
    "Русский" to R.string.language_russian,
    "Appearance" to R.string.appearance,
    "Follow system" to R.string.theme_system,
    "Dark" to R.string.theme_dark,
    "Light" to R.string.theme_light,
    "Debloating" to R.string.debloating,
    "Default method" to R.string.default_method,
    "Fallback to uninstall-for-user" to R.string.fallback_uninstall,
    "Some firmwares (One UI, EMUI, MagicOS) refuse to disable some packages. Uninstall them for this user instead (also reversible)." to R.string.fallback_uninstall_detail,
    "Skip recently used apps" to R.string.skip_recent_apps,
    "Prefer root over Shizuku" to R.string.prefer_root,
    "Only matters when both are available." to R.string.prefer_root_detail,
    "About" to R.string.about,
    "Version" to R.string.version,
    "Package database" to R.string.package_database,
    "License" to R.string.license,
    "Source code on GitHub" to R.string.source_github,
    "Access setup" to R.string.access_setup,
    "Device information" to R.string.device_information,
    "Compatibility report" to R.string.compatibility_report,
    "Detecting device…" to R.string.device_detecting,
    "Reading device…" to R.string.device_reading,
    "Scan again" to R.string.scan_again,
    "No Google services" to R.string.no_google_services,
    "Installed packages" to R.string.installed_packages,
    "System packages" to R.string.system_packages,
    "Removable (Levels 1–3)" to R.string.removable_levels,
    "Disabled or removed" to R.string.disabled_removed,
    "Debloat progress" to R.string.debloat_progress,
    "Share of the optional packages at this level that are already off." to R.string.progress_optional_packages,
    "Choose a debloat level" to R.string.choose_level,
    "Optimization recommendations" to R.string.optimization_recommendations,
    "Scanning…" to R.string.scanning,
    "Scanning packages…" to R.string.scanning_packages,
    "No recommendations right now." to R.string.no_recommendations,
    "Limited access" to R.string.limited_access,
    "Set up" to R.string.setup,
    "Compatibility" to R.string.compatibility,
    "What Prune can do on this device" to R.string.what_prune_can_do,
    "Share report" to R.string.share_report,
    "Manufacturer" to R.string.manufacturer,
    "Integration" to R.string.integration,
    "Android" to R.string.android,
    "Firmware" to R.string.firmware,
    "Not detected" to R.string.not_detected,
    "Google services" to R.string.google_services,
    "Installed" to R.string.installed,
    "Not available" to R.string.not_available,
    "Access" to R.string.access,
    "Current tier" to R.string.current_tier,
    "Running, Prune authorized" to R.string.running_authorized,
    "Running, not authorized" to R.string.running_not_authorized,
    "Installed, not running" to R.string.installed_not_running,
    "Not installed" to R.string.not_installed,
    "Root" to R.string.root,
    "Granted" to R.string.granted,
    "Not granted" to R.string.not_granted,
    "Usage access" to R.string.usage_access,
    "Write secure settings" to R.string.write_secure_settings,
    "Set up access" to R.string.set_up_access,
    "Operations" to R.string.operations,
    "Known limitations" to R.string.known_limitations,
    "Duplicate apps" to R.string.duplicate_apps,
    "App types installed more than once" to R.string.app_types_multiple,
    "No duplicates" to R.string.no_duplicates,
    "All sources" to R.string.all_sources,
    "Enabled" to R.string.enabled,
    "Disabled / removed" to R.string.disabled_removed_filter,
    "Duplicates" to R.string.duplicates,
    "Search name or package" to R.string.search_package,
    "Scanning" to R.string.scanning_packages_title,
    "Reading installed packages…" to R.string.reading_installed,
    "No packages" to R.string.no_packages,
    "Nothing matches these filters." to R.string.no_filter_matches,
    "This package is not installed." to R.string.package_not_installed,
    "Protected" to R.string.risk_protected_label,
    "Prune will not disable or remove this package." to R.string.package_will_not_change,
    "What it is" to R.string.what_it_is,
    "Before you change it" to R.string.before_you_change,
    "Details" to R.string.details,
    "Category" to R.string.category,
    "Installed by" to R.string.installed_by,
    "Same job as" to R.string.same_job_as,
    "Variant" to R.string.variant,
    "Region-specific" to R.string.region_specific,
    "Status" to R.string.status,
    "Risk" to R.string.risk,
    "Recommended" to R.string.recommended,
    "Debloat level" to R.string.debloat_level,
    "Custom only" to R.string.custom_only,
    "Not part of any level" to R.string.not_any_level,
    "System app" to R.string.system_app,
    "Yes (updated)" to R.string.yes_updated,
    "Yes" to R.string.yes,
    "No" to R.string.no,
    "Shared user" to R.string.shared_user,
    "Last opened" to R.string.last_opened,
    "Depends on" to R.string.depends_on,
    "Needed by" to R.string.needed_by,
    "Possible consequences" to R.string.possible_consequences,
    "How to bring it back" to R.string.bring_back,
    "Actions" to R.string.actions,
    "Disable…" to R.string.disable,
    "Uninstall for this user…" to R.string.uninstall_for_user,
    "Enable…" to R.string.enable,
    "Reinstall and enable…" to R.string.reinstall_enable,
    "Needs Shizuku or root to apply, or export the change as an ADB script on the next screen." to R.string.needs_shizuku,
    "Uninstall app (system dialog)" to R.string.uninstall_system_dialog,
    "Open in Android Settings" to R.string.open_android_settings,
    "Pick a level. You review every change before anything happens." to R.string.pick_level,
    "Every level is a starting point: on the next screen you tell Prune which manufacturer and Google features you use, and untick anything you want to keep." to R.string.level_starting_point,
    "pre-selected" to R.string.pre_selected,
    "Features you use" to R.string.features_you_use,
    "Packages behind the features you keep ticked are never selected. Untick what you never use." to R.string.features_kept,
    "Options" to R.string.options,
    "Include Google apps" to R.string.include_google,
    "YouTube, Google TV, Meet, Gemini, Google One... Google Play Services is always kept." to R.string.google_apps_detail,
    "Restrict background of unused apps" to R.string.restrict_background_unused,
    "Method" to R.string.method,
    "Selected" to R.string.selected,
    "None" to R.string.none,
    "Nothing selected. Everything at this level is already off, or kept by your answers above." to R.string.nothing_selected,
    "Why this works" to R.string.why_works,
    "Requires" to R.string.requires,
    "Current scales" to R.string.current_scales,
    "Refresh rate" to R.string.refresh_rate,
    "Grant usage access" to R.string.grant_usage_access,
    "No unused apps that still run in the background." to R.string.no_unused_apps,
    "Revoke all…" to R.string.revoke_all,
    "Turn off notifications" to R.string.turn_off_notifications,
    "Clear app caches" to R.string.clear_app_caches,
    "Clear all app caches…" to R.string.clear_all_caches,
    "Storage maintenance" to R.string.storage_maintenance,
    "Run storage maintenance (fstrim)…" to R.string.run_fstrim,
    "Largest apps" to R.string.largest_apps,
    "Compile apps now" to R.string.compile_apps,
    "Compile apps now…" to R.string.compile_apps_now,
    "Show system apps" to R.string.show_system_apps,
    "All" to R.string.all,
    "Review" to R.string.review,
    "Review changes" to R.string.review_changes,
    "Review…" to R.string.review_selected,
    "No changes yet" to R.string.no_changes_yet,
    "Everything Prune changes is recorded here with the state before the change, so it can be undone." to R.string.history_undo,
    "System packages that are currently disabled or removed for this user — by Prune or by any other tool." to R.string.system_packages_off,
    "All system packages are on" to R.string.all_system_on,
    "Nothing to restore." to R.string.nothing_restore,
    "Restore original state" to R.string.restore_original,
    "Puts every package Prune ever changed back to the state it had the first time Prune touched it." to R.string.restore_original_detail,
    "Emergency restore script" to R.string.emergency_restore,
    "An ADB script that re-enables every disabled or removed system package. Keep a copy on your computer: it works even if Prune or Shizuku are not available." to R.string.emergency_restore_detail,
    "Save" to R.string.save,
    "Share" to R.string.share,
    "Export history" to R.string.export_history,
    "Every change with its original state, as JSON." to R.string.every_change_json,
    "Save history" to R.string.save_history,
    "Batch" to R.string.batch,
    "Not found." to R.string.not_found,
    "Check results" to R.string.check_results,
    "Undo" to R.string.undo,
    "Undone" to R.string.undone,
    "Before" to R.string.before_after,
    "After" to R.string.after,
    "Applying changes" to R.string.applying_changes,
    "Don't close Prune until it is finished." to R.string.do_not_close,
    "Finished" to R.string.finished,
    "Undo all" to R.string.undo_all,
    "Done" to R.string.done,
    "Verified by reading the state back from Android. Saved in Restore → History." to R.string.verified_state,
    "Not applied" to R.string.not_applied,
    "Applied" to R.string.applied,
    "Nothing to review." to R.string.nothing_to_review,
    "Set up Shizuku to apply" to R.string.set_up_shizuku_apply,
    "Export as ADB script" to R.string.export_adb,
    "Nothing has been changed yet. Read the list, remove anything you want to keep, then apply." to R.string.nothing_changed,
    "with warnings" to R.string.with_warnings,
    "Not reversible" to R.string.not_reversible,
    "Fallback: uninstall for user" to R.string.fallback_uninstall_short,
    "What this does and the exact command" to R.string.what_exact_command,
    "Three permission levels" to R.string.three_permission_levels,
    "1 · Standard (always)" to R.string.standard_always,
    "Scan every package, explain it, show usage, open app settings, uninstall apps you installed." to R.string.standard_description,
    "2 · ADB level (Shizuku, no root)" to R.string.adb_level,
    "Disable, uninstall-for-user and restore system packages, background restrictions, permissions, battery exemptions, animations, cache trimming." to R.string.adb_level_description,
    "3 · Root (optional)" to R.string.root_optional,
    "The same operations through su. Prune does not need root for anything; it is only an alternative to Shizuku." to R.string.root_description,
    "Shizuku (recommended)" to R.string.shizuku_recommended,
    "Shizuku installed" to R.string.shizuku_installed,
    "Free, open-source app by RikkaApps. Lets apps use ADB-level commands without a computer after setup." to R.string.shizuku_free_description,
    "Shizuku running" to R.string.shizuku_running,
    "Prune authorized" to R.string.prune_authorized,
    "This Shizuku version is too old. Update Shizuku." to R.string.shizuku_old,
    "Prune was denied in Shizuku, so Shizuku won't ask again. Open Shizuku, go to Authorized applications and turn Prune on." to R.string.shizuku_denied,
    "Download Shizuku from GitHub" to R.string.download_shizuku,
    "Open in my app store" to R.string.open_store,
    "Open Shizuku" to R.string.open_shizuku,
    "Authorize Prune in Shizuku" to R.string.authorize_prune,
    "Shizuku is ready · Refresh" to R.string.refresh_shizuku,
    "Test connection" to R.string.test_connection,
    "Open Developer options" to R.string.developer_options,
    "Extra permissions" to R.string.extra_permissions,
    "Finds apps you don't use, shows screen time and per-app storage. Nothing leaves the phone." to R.string.usage_access_detail,
    "Lets Prune change animation scales directly." to R.string.secure_settings_detail,
    "Open usage access settings" to R.string.open_usage_settings,
    "Root access" to R.string.root_access,
    "Request root access" to R.string.request_root,
    "Without Shizuku or root" to R.string.without_shizuku,
    "Every plan can be exported as an ADB script on the review screen and run from a computer. Prune records it and checks the results afterwards." to R.string.export_plan_detail,
    "Model" to R.string.device_model,
    "Model number" to R.string.model_number,
    "Device code" to R.string.device_code,
    "Brand" to R.string.brand,
    "Build" to R.string.build,
    "Security patch" to R.string.security_patch,
    "Carrier" to R.string.carrier,
    "RAM" to R.string.ram,
    "Storage" to R.string.storage,
    "Android user" to R.string.android_user,
    "Generic compatibility" to R.string.generic_support,
    "Experimental" to R.string.experimental,
    "Fully implemented and tested" to R.string.fully_tested,
    "Implemented, partially tested" to R.string.partially_tested,
    "Unsupported" to R.string.unsupported,
    "Standard (no extra access)" to R.string.standard_no_access,
    "Shizuku or root" to R.string.shizuku_or_root,
    "Shizuku, root, or the WRITE_SECURE_SETTINGS grant" to R.string.shizuku_root_secure,
    "Scan and classify packages" to R.string.operation_scan,
    "Uninstall apps you installed (system dialog)" to R.string.operation_uninstall_own,
    "Export changes as an ADB script" to R.string.operation_script,
    "App usage, unused apps and storage per app" to R.string.operation_usage,
    "Disable system apps" to R.string.operation_disable,
    "Uninstall system apps for this user" to R.string.operation_uninstall_user,
    "Restore and re-enable apps" to R.string.operation_restore,
    "Restrict background activity" to R.string.operation_background,
    "Revoke and grant permissions" to R.string.operation_permissions,
    "Turn off app notifications" to R.string.operation_notifications,
    "Remove battery-optimization exemptions" to R.string.operation_battery,
    "Change animation speed" to R.string.operation_animations,
    "Clear all app caches" to R.string.operation_caches,
    "Storage maintenance (fstrim)" to R.string.operation_fstrim,
    "Battery estimates per app" to R.string.operation_battery_estimates,
    "Available" to R.string.status_available,
    "Needs Shizuku or root" to R.string.status_needs_shizuku,
    "Needs usage access" to R.string.status_needs_usage,
    "Not supported on this Android version" to R.string.status_unsupported,
    "Safe" to R.string.risk_safe,
    "Optional app. Nothing else depends on it." to R.string.risk_optional,
    "Low risk" to R.string.risk_low,
    "Optional feature. You lose only that feature." to R.string.risk_low_meaning,
    "Moderate" to R.string.risk_moderate,
    "Part of a manufacturer or Google feature. Read the warning before removing." to R.string.risk_moderate_meaning,
    "Unknown" to R.string.risk_unknown,
    "Prune does not know what this package does. Only for experienced users." to R.string.risk_unknown_meaning,
    "High risk" to R.string.risk_high,
    "Core feature or used by other apps. Only for experienced users." to R.string.risk_high_meaning,
    "Google" to R.string.category_google,
    "Third-party preload" to R.string.category_preload,
    "Android core" to R.string.category_android_core,
    "Other system" to R.string.category_other_system,
    "Installed by you" to R.string.category_user,
    "Removed for this user" to R.string.status_removed,
    "Keep" to R.string.action_keep,
    "Review before changing" to R.string.action_review,
    "Uninstall normally" to R.string.action_uninstall,
    "Reversible at any time with Prune, ADB or Settings." to R.string.method_reversible,
    "Animation speed" to R.string.optimization_animations,
    "Display and effects" to R.string.optimization_display,
    "Background activity" to R.string.optimization_background,
    "Battery optimization exemptions" to R.string.optimization_battery,
    "Sensitive permissions" to R.string.optimization_permissions,
    "Notifications" to R.string.optimization_notifications,
    "Storage and cache" to R.string.optimization_storage,
    "Resource usage" to R.string.optimization_resources,
    "App compilation" to R.string.optimization_compilation,
    "Android debloater & optimizer" to R.string.android_tagline,
    "Custom mode lists every package Prune allows you to change, including high-risk ones. Protected packages (telephony, System UI, security, biometrics, core Android) are not listed and cannot be selected." to R.string.custom_mode_detail,
    "Needs usage access (Setup screen)." to R.string.needs_usage_setup,
    "History, undo and recovery" to R.string.history_undo_title,
    "Saved." to R.string.save_succeeded,
    "Could not save the file." to R.string.save_failed,
    "Script saved." to R.string.script_saved,
    "Could not save the script." to R.string.script_save_failed,
    "Only changes with a real technical effect. No placebo." to R.string.no_placebo,
    "Prune does not kill processes, change CPU/GPU governors or touch thermal management. Those make phones less stable and often use more battery, not less." to R.string.no_thermal_changes,
    "1× (default)" to R.string.one_x_default,
    "Without Shizuku you can still export the change as an ADB script on the review screen." to R.string.without_shizuku_export,
    "Default (adaptive)" to R.string.default_adaptive,
    "Cap at 60 Hz" to R.string.cap_60,
    "Turn off window blur" to R.string.turn_off_blur,
    "Removes the blurred background behind dialogs and the notification shade." to R.string.blur_detail,
    "Turn on window blur" to R.string.turn_on_blur,
    "High contrast text" to R.string.high_contrast,
    "Draws text with an outline for better readability." to R.string.contrast_detail,
    "High contrast text on" to R.string.contrast_on,
    "High contrast text off" to R.string.contrast_off,
    "Usage access is needed to know which apps you don't use." to R.string.need_usage_unused,
    "Remove battery exemptions" to R.string.remove_battery_exemptions,
    "Android or the manufacturer exempt these themselves. They cannot be changed from here." to R.string.system_exemptions_detail,
    "No apps hold sensitive permissions." to R.string.no_sensitive_permissions,
    "Notification permission exists from Android 13. Use Settings → Notifications on this version." to R.string.notification_permission_note,
    "Usage access is needed to read app sizes." to R.string.need_usage_storage,
    "Usage access is needed for screen time." to R.string.need_usage_screen_time,
    "Battery estimates need Shizuku or root (they come from dumpsys batterystats)." to R.string.battery_estimate_note,
    "Battery figures are Android's own estimate since the last full charge. They are approximate and not available on every firmware." to R.string.battery_estimate_detail,
    "Runs the same job Android runs overnight. It can take 5–20 minutes and the phone may get warm. Best done while charging." to R.string.compile_detail,
    "Off: only apps you installed and third-party preloads." to R.string.only_user_apps,
    "If the phone misbehaves after a change: open Restore → History → Undo. If the phone cannot be used normally, connect it to a computer and run the emergency restore script, or run: adb shell pm install-existing <package>" to R.string.restore_recovery_warning,
    "What Prune can do depends on the access you give it" to R.string.what_access_means,
    "Connect to Wi-Fi. In Developer options turn on Wireless debugging (Android 11+; on older versions use the computer method below)." to R.string.step_wifi_debug,
    "Open Shizuku → Start via Wireless debugging → Pairing. Shizuku shows a notification." to R.string.step_open_pairing,
    "In Wireless debugging, tap Pair device with pairing code. Type the code into Shizuku's notification." to R.string.step_pair_code,
    "In Shizuku tap Start. Then come back here and tap Authorize Prune, then Allow." to R.string.step_start_service,
    "Shizuku stops when the phone reboots or Wi-Fi changes. Open Shizuku and tap Start again (pairing is remembered, no new code needed)." to R.string.step_restart,
    "Pairing keeps failing? Keep the Wireless debugging screen open in split screen or a pop-up window while you type the code: some phones cancel pairing when you leave that screen." to R.string.step_pairing_fails,
    "With a computer instead: enable USB debugging, connect the phone and run the command Shizuku shows under \"Start by connecting to a computer\", usually:" to R.string.computer_method,
    "Or from a computer:" to R.string.open_usage_or,
    "Only if the phone is rooted (Magisk, KernelSU, APatch). Rooting usually needs an unlocked bootloader, can break banking and payment apps, and on Samsung trips Knox permanently. Prune never asks you to root." to R.string.root_safety_detail,
    "Prune is not affiliated with any phone manufacturer or with Google. Brand and product names are trademarks of their owners." to R.string.about_disclaimer,
    "Minimal" to R.string.level_minimal,
    "Balanced" to R.string.level_balanced,
    "Aggressive" to R.string.level_aggressive,
    "Extreme / Custom" to R.string.level_custom,
    "A cleaner phone without real changes." to R.string.level_minimal_summary,
    "Noticeably lighter, ecosystem kept." to R.string.level_balanced_summary,
    "As light as reasonably possible." to R.string.level_aggressive_summary,
    "Every package, your choice." to R.string.level_custom_summary,
    "Disable" to R.string.action_disable_label,
    "Disabled" to R.string.status_disabled,
    "System-critical. Prune never changes it." to R.string.risk_protected_meaning,
    "Uninstall for this user" to R.string.action_uninstall_user_label,
    "Enable" to R.string.change_enable,
    "Uninstall for user" to R.string.change_uninstall_user,
    "Reinstall" to R.string.change_reinstall,
    "Uninstall app" to R.string.change_uninstall_app,
    "Change background access" to R.string.change_background,
    "Revoke permission" to R.string.change_revoke_permission,
    "Grant permission" to R.string.change_grant_permission,
    "Remove battery exemption" to R.string.change_remove_battery_exemption,
    "Restore battery exemption" to R.string.change_restore_battery_exemption,
    "Change setting" to R.string.change_setting,
    "Optimize apps" to R.string.change_optimize_apps,
    "Turns the app off for this user. It stops running, disappears from the app drawer and keeps its data. Reversible at any time with Prune, ADB or Settings." to R.string.remove_method_disable_detail,
    "Removes the app and its data for this user. The original copy stays in the system partition, so it can be reinstalled at any time (Prune restore or `pm install-existing`) and comes back after a factory reset." to R.string.remove_method_uninstall,
    "Removes promoted apps, carrier apps and third-party preloads (Facebook, Netflix, ...)" to R.string.level_detail_minimal_1,
    "Turns off optional manufacturer extras: tips, promotion feeds, ad services, AR stickers" to R.string.level_detail_minimal_2,
    "Keeps every manufacturer ecosystem feature and all Google services" to R.string.level_detail_minimal_3,
    "Everything in Minimal" to R.string.level_detail_balanced_1,
    "Removes diagnostics and data-collection services that run in the background" to R.string.level_detail_balanced_2,
    "Removes optional manufacturer apps (game launchers, email, data-transfer helpers...)" to R.string.level_detail_balanced_3,
    "Optional: removes Google apps you don't need" to R.string.level_detail_balanced_4,
    "Optional: restricts background activity of apps you haven't used for 30 days" to R.string.level_detail_balanced_5,
    "Everything in Balanced, Google apps included by default" to R.string.level_detail_aggressive_1,
    "Removes more manufacturer components and optional system parts" to R.string.level_detail_aggressive_2,
    "Removes the parts of ecosystem features you say you don't use" to R.string.level_detail_aggressive_3,
    "Expect to lose features: read every warning in the review" to R.string.level_detail_aggressive_4,
    "Lists every changeable package with its risk" to R.string.level_detail_custom_1,
    "Starts from the Aggressive selection: you add or remove items one by one" to R.string.level_detail_custom_2,
    "High-risk and unknown packages need an extra confirmation" to R.string.level_detail_custom_3,
    "Protected packages stay locked, even here" to R.string.level_detail_custom_4,
    "Google apps not included" to R.string.plan_google_not_included,
    "High risk: select only if you are sure" to R.string.plan_high_risk,
    "Unknown purpose: select only if you know what it does" to R.string.plan_unknown_purpose,
    "Not in the default selection" to R.string.plan_not_default,
    "precise location" to R.string.permission_precise_location,
    "approximate location" to R.string.permission_approx_location,
    "background location" to R.string.permission_background_location,
    "camera" to R.string.permission_camera,
    "microphone" to R.string.permission_microphone,
    "contacts" to R.string.permission_contacts,
    "edit contacts" to R.string.permission_edit_contacts,
    "calendar" to R.string.permission_calendar,
    "read SMS" to R.string.permission_read_sms,
    "send SMS" to R.string.permission_send_sms,
    "receive SMS" to R.string.permission_receive_sms,
    "call log" to R.string.permission_call_log,
    "make calls" to R.string.permission_make_calls,
    "phone state" to R.string.permission_phone_state,
    "body sensors" to R.string.permission_body_sensors,
    "physical activity" to R.string.permission_physical_activity,
    "photos" to R.string.permission_photos,
    "videos" to R.string.permission_videos,
    "music and audio" to R.string.permission_music,
    "files and media" to R.string.permission_files,
    "nearby devices" to R.string.permission_nearby_devices,
    "nearby Wi-Fi devices" to R.string.permission_nearby_wifi,
    "notifications" to R.string.permission_notifications,
    "Dedicated rules and known firmware limitations are built in, tested only with simulated devices. Expect surprises: review every change." to R.string.compat_experimental_meaning,
    "Dedicated rules exist and the debloat engine is tested on stock Android, but not on this brand's hardware yet." to R.string.compat_partial_meaning,
    "No dedicated integration. The generic Android rules and the community database are used." to R.string.compat_generic_meaning,
    "Prune's automated tests run in this environment." to R.string.compat_tested_meaning,
    "Prune cannot work here." to R.string.compat_unsupported_meaning,
    "Settings → About phone → tap OS version (HyperOS) or MIUI version 7 times." to R.string.xiaomi_setup_step_1,
    "Developer options are in Settings → Additional settings." to R.string.xiaomi_setup_step_2,
    "In Developer options also turn on \"USB debugging (Security settings)\". Without it Xiaomi blocks permission, background and animation changes over ADB/Shizuku. Xiaomi requires a SIM card and a Xiaomi account to turn it on." to R.string.xiaomi_setup_step_3,
    "Needs \"USB debugging (Security settings)\" in Developer options on Xiaomi firmware." to R.string.xiaomi_caveat,
    "Needs \"Disable permission monitoring\" in Developer options on ColorOS-based firmware." to R.string.oplus_caveat,
    "Refused for some Samsung packages; Prune then uninstalls for this user instead (reversible)." to R.string.samsung_disable_caveat,
    "Often refused by this firmware; Prune then uninstalls for this user instead (reversible)." to R.string.firmware_disable_caveat,
    "USB debugging (Security settings)" to R.string.xiaomi_limitation_title,
    "Needed for `pm grant/revoke`, app-ops and settings changes. Disabling and removing apps works without it." to R.string.xiaomi_limitation_text,
    "Updates can bring apps back" to R.string.updates_restore_title,
    "HyperOS/MIUI updates sometimes re-enable or reinstall removed system apps. Run your profile again after an update." to R.string.updates_restore_text,
    "Core MIUI packages" to R.string.miui_core_title,
    "Removing the Security app, permission manager or core MIUI packages can bootloop: Prune keeps them locked." to R.string.miui_core_text,
    "Running as root." to R.string.running_as_root,
    "Connection failed" to R.string.connection_failed,
    "History" to R.string.tab_history,
    "On this device" to R.string.tab_on_device,
    "Tools" to R.string.tab_tools,
    "Root (optional)" to R.string.root_optional_section,
    "This screen has a single refresh rate, so there is nothing to change." to R.string.no_single_refresh_rate,
    "Changing background access needs Shizuku or root. You can also set each app to \"Restricted\" in Settings → Apps → app → Battery." to R.string.background_change_needs_shizuku,
    "Open Shizuku to allow Prune" to R.string.open_shizuku_allow,
    "Package descriptions come from the Universal Android Debloater Next Generation community list (GPL-3.0). Prune's own safety rules always override it." to R.string.community_description_attribution,
    "Compatibility levels: Fully tested · Partially tested · Experimental · Generic · Unsupported. Prune never calls a device fully supported unless its automated tests ran on it. Share this report when you open an issue on GitHub." to R.string.compatibility_levels_banner,
    "Phones often ship a manufacturer app and a Google app for the same job. Keep the one you use; the others can usually be disabled. Prune never selects them automatically." to R.string.duplicate_apps_help,
    "Reading…" to R.string.reading_short,
    "Prune has no privileged access right now. Set up Shizuku (or root) to apply directly, or export the plan as an ADB script to run from a computer." to R.string.privileged_access_missing,
    "Review restore…" to R.string.review_restore
)

@Composable
private fun translated(text: String): String {
    val context = LocalContext.current
    val language = context.resources.configuration.locales[0]?.language.orEmpty()
    return remember(text, language) {
        translateText(text, context, language == "ru")
    }
}

private fun translateText(
    text: String,
    context: android.content.Context,
    isRussian: Boolean,
): String {
    if (!isRussian) return text

    val allUppercase = text.any { it.isLetter() } && text == text.uppercase(Locale.ROOT)
    val lookupText = if (allUppercase) {
        text.lowercase(Locale.ROOT).replaceFirstChar { it.titlecase(Locale.ROOT) }
    } else text

    val id = russianStrings[text] ?: russianStrings[lookupText]
    val value = if (id != null) {
        runCatching { context.getString(id) }.getOrDefault(text)
    } else {
        val translated = translateDynamic(text, context)
        if (translated != text) translated
        else if (allUppercase) {
            val normalized = translateDynamic(lookupText, context)
            if (normalized != lookupText) normalized else text
        } else text
    }
    return if (allUppercase && value != text) value.uppercase(Locale.ROOT) else value

}
private val dynamicRegexCache = mutableMapOf<String, Regex>()

private fun cachedRegex(pattern: String): Regex = synchronized(dynamicRegexCache) {
    dynamicRegexCache.getOrPut(pattern) { Regex(pattern) }
}

private fun translateDynamic(text: String, context: android.content.Context): String {
    cachedRegex("^(.+): experimental support\\. Prune has dedicated rules for this brand, but they are not tested on real hardware yet\\. Review every change\\.$")
        .matchEntire(text)?.let { return context.getString(R.string.home_experimental_notice, it.groupValues[1]) }
    cachedRegex("^(.+): generic compatibility\\. Prune uses its generic Android rules and the community database for this brand\\. Review every change\\.$")
        .matchEntire(text)?.let { return context.getString(R.string.home_generic_notice, it.groupValues[1]) }
    cachedRegex("^Review (\\d+) changes?$").matchEntire(text)?.let {
        return "Проверить изменения (" + it.groupValues[1] + ")"
    }
    cachedRegex("^(\\d+) selected$").matchEntire(text)?.let {
        return "Выбрано: " + it.groupValues[1]
    }
    cachedRegex("^Selected \\((\\d+)\\)$").matchEntire(text)?.let {
        return "Выбрано (" + it.groupValues[1] + ")"
    }
    cachedRegex("^Not pre-selected \\((\\d+)\\)$").matchEntire(text)?.let {
        return "Не выбрано заранее (" + it.groupValues[1] + ")"
    }
    cachedRegex("^Kept because of your answers \\((\\d+)\\)$").matchEntire(text)?.let {
        return "Сохранено по твоим ответам (" + it.groupValues[1] + ")"
    }
    cachedRegex("^Exempt apps you can change \\((\\d+)\\)$").matchEntire(text)?.let {
        return "Приложения с изменяемыми исключениями (" + it.groupValues[1] + ")"
    }
    cachedRegex("^Exempted by the system \\((\\d+)\\)$").matchEntire(text)?.let {
        return "Исключения, установленные системой (" + it.groupValues[1] + ")"
    }
    cachedRegex("^(\\d+) of (\\d+) packages$").matchEntire(text)?.let {
        return "${it.groupValues[1]} из ${it.groupValues[2]} пакетов"
    }
    cachedRegex("^(\\d+) of (\\d+) packages \\((\\d+) %\\)$").matchEntire(text)?.let {
        return "${it.groupValues[1]} из ${it.groupValues[2]} пакетов (${it.groupValues[3]}%)"
    }
    cachedRegex("^Apply (\\d+) changes? via (.+)$").matchEntire(text)?.let {
        return "Применить ${it.groupValues[1]} изменений через ${it.groupValues[2]}"
    }
    cachedRegex("^Scan failed: (.*)$").matchEntire(text)?.let {
        return "Ошибка сканирования: ${it.groupValues[1]}"
    }
    cachedRegex("^Last opened (.+)$").matchEntire(text)?.let {
        return "Последний запуск: " + translateDynamic(it.groupValues[1], context)
    }
    if (text == "today") return "сегодня"
    if (text == "yesterday") return "вчера"
    if (text == "never (in the last 90 days)") return "никогда (за последние 90 дней)"
    cachedRegex("^(\\d+) days ago$").matchEntire(text)?.let {
        return it.groupValues[1] + " дн. назад"
    }
    cachedRegex("^(\\d+) min$").matchEntire(text)?.let {
        return it.groupValues[1] + " мин"
    }
    cachedRegex("^(\\d+) h (\\d+) min$").matchEntire(text)?.let {
        return it.groupValues[1] + " ч " + it.groupValues[2] + " мин"
    }
    cachedRegex("^On this device: (\\d+) succeeded, (\\d+) failed$").matchEntire(text)?.let {
        return "На этом устройстве: успешно — ${it.groupValues[1]}, ошибок — ${it.groupValues[2]}"
    }
    cachedRegex("^Always (\\d+) Hz$").matchEntire(text)?.let {
        return "Всегда ${it.groupValues[1]} Гц"
    }
    cachedRegex("^Refresh rate: (.+)$").matchEntire(text)?.let {
        return "Частота обновления: ${it.groupValues[1]}"
    }
    cachedRegex("^Animation speed (.+)$").matchEntire(text)?.let {
        return "Скорость анимации: ${it.groupValues[1]}"
    }
    cachedRegex("^Requires: (.+)$").matchEntire(text)?.let {
        return "Требуется: ${it.groupValues[1]}"
    }
    cachedRegex("^(.+) \\((\\d+)\\)$").matchEntire(text)?.let {
        val rawLabel = it.groupValues[1]
        val normalized = rawLabel.lowercase(Locale.ROOT).replaceFirstChar { ch -> ch.titlecase(Locale.ROOT) }
        val id = russianStrings[rawLabel] ?: russianStrings[normalized]
        if (id != null) {
            val label = runCatching { context.getString(id) }.getOrDefault(rawLabel)
            return "$label (${it.groupValues[2]})"
        }
    }
    cachedRegex("^(\\d+) packages selected$").matchEntire(text)?.let {
        return "${it.groupValues[1]} приложений выбрано"
    }
    cachedRegex("^(\\d+) changes?$").matchEntire(text)?.let {
        return "Изменений: ${it.groupValues[1]}"
    }
    cachedRegex("^(\\d+) (high risk|low risk|moderate|unknown|safe|protected)$").matchEntire(text)?.let {
        val risk = it.groupValues[2].replaceFirstChar { ch -> ch.titlecase(Locale.ROOT) }
        val id = russianStrings[risk]
        val label = id?.let { resource -> runCatching { context.getString(resource) }.getOrNull() }
        if (label != null) return "${it.groupValues[1]} ${label.lowercase(Locale.ROOT)}"
    }
    cachedRegex("^On this device \\((\\d+)\\)$").matchEntire(text)?.let {
        return context.getString(R.string.on_this_device) + " (${it.groupValues[1]})"
    }
    cachedRegex("^Access: (.+)$").matchEntire(text)?.let {
        return "Доступ: ${it.groupValues[1]}"
    }
    cachedRegex("^You use (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.plan_you_use, it.groupValues[1])
    }
    cachedRegex("^You opened it in the last (\\d+) days$").matchEntire(text)?.let {
        return context.getString(R.string.plan_opened_recently, it.groupValues[1].toInt())
    }
    cachedRegex("^Level (\\d+) and above$").matchEntire(text)?.let {
        return context.getString(R.string.plan_level_above, it.groupValues[1].toInt())
    }
    cachedRegex("^Other (.+) on this phone$").matchEntire(text)?.let {
        return context.getString(R.string.plan_same_job, it.groupValues[1])
    }
    cachedRegex("^Start Shizuku on (.+) \\(no computer needed\\)$").matchEntire(text)?.let {
        return context.getString(R.string.start_shizuku_phone, it.groupValues[1])
    }
    cachedRegex("^Community rating \\(UAD-ng\\): (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.plan_community_rating, it.groupValues[1])
    }
    cachedRegex("^(.+) — (.+)$").matchEntire(text)?.let {
        fun localize(part: String): String {
            val normalized = part.lowercase(Locale.ROOT).replaceFirstChar { ch -> ch.titlecase(Locale.ROOT) }
            val id = russianStrings[part] ?: russianStrings[normalized] ?: return part
            return runCatching { context.getString(id) }.getOrDefault(part)
        }
        return localize(it.groupValues[1]) + " — " + localize(it.groupValues[2])
    }
    cachedRegex("^(.+) · requires (.+)$").matchEntire(text)?.let {
        fun localize(part: String): String {
            val id = russianStrings[part] ?: return part
            return runCatching { context.getString(id) }.getOrDefault(part)
        }
        return localize(it.groupValues[1]) + " · требуется " + localize(it.groupValues[2])
    }
    cachedRegex("^Screen supports: (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.screen_refresh_supports, it.groupValues[1])
    }
    cachedRegex("^Not applied \\((\\d+)\\)$").matchEntire(text)?.let {
        return "Не применено (${it.groupValues[1]})"
    }
    cachedRegex("^(\\d+) of (\\d+)$").matchEntire(text)?.let {
        return "${it.groupValues[1]} из ${it.groupValues[2]}"
    }
    cachedRegex("^(\\d+) app types installed more than once$").matchEntire(text)?.let {
        return "${it.groupValues[1]} типов приложений установлено более одного раза"
    }
    cachedRegex("^(.+) applied$").matchEntire(text)?.let {
        return "Применено: ${it.groupValues[1]}"
    }
    cachedRegex("^(.+) failed$").matchEntire(text)?.let {
        return "Ошибок: ${it.groupValues[1]}"
    }
    cachedRegex("^(.+) to check$").matchEntire(text)?.let {
        return "Требуют проверки: ${it.groupValues[1]}"
    }
    cachedRegex("^(.+) undone$").matchEntire(text)?.let {
        return "Восстановлено: ${it.groupValues[1]}"
    }
    cachedRegex("^Restore all (\\d+)…$").matchEntire(text)?.let {
        return "Восстановить всё (${it.groupValues[1]})…"
    }
    cachedRegex("^I understand that (\\d+) high-risk or unknown changes? can break features of this phone, and that I can undo them in Restore\\.$").matchEntire(text)?.let {
        val n = it.groupValues[1].toInt()
        return if (n == 1) "Я понимаю, что одно изменение с высоким риском или неизвестным назначением может нарушить работу функций телефона и что его можно отменить в разделе «Восстановление»."
        else context.getString(R.string.high_risk_confirmation, n)
    }
    cachedRegex("^Puts every package Prune ever changed back to the state it had the first time Prune touched it \\((\\d+) packages recorded\\)\\.$").matchEntire(text)?.let {
        return context.getString(R.string.restore_current_original_detail, it.groupValues[1].toInt())
    }
    cachedRegex("^(.+) used of (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.format_used_free, it.groupValues[1], it.groupValues[2])
    }
    cachedRegex("^(.+) free · app caches (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.format_free_cache, it.groupValues[1], it.groupValues[2])
    }
    cachedRegex("^(.+) · cache (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.format_cache_total, it.groupValues[1], it.groupValues[2])
    }
    cachedRegex("^(\\d+)\\. (.+)$").matchEntire(text)?.let {
        val step = it.groupValues[2]
        val id = russianStrings[step]
        val translatedStep = id?.let { resource -> runCatching { context.getString(resource) }.getOrNull() } ?: step
        return "${it.groupValues[1]}. $translatedStep"
    }
    if (text.startsWith("With a computer instead: enable USB debugging")) {
        return context.getString(R.string.computer_method)
    }
    cachedRegex("^Before: (.+)$").matchEntire(text)?.let {
        return "До: " + translateDynamic(it.groupValues[1], context)
    }
    cachedRegex("^After: (.+)$").matchEntire(text)?.let {
        return "После: " + translateDynamic(it.groupValues[1], context)
    }
    cachedRegex("^Last error: (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.last_error, it.groupValues[1])
    }
    cachedRegex("^Grant both with (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.shizuku_grant_both, it.groupValues[1])
    }
    cachedRegex("^Window (.+)× · Transition (.+)× · Animator (.+)×$").matchEntire(text)?.let {
        return context.getString(R.string.window_animation_scales, it.groupValues[1], it.groupValues[2], it.groupValues[3])
    }
    cachedRegex("^(.+) of (.+) packages \\((.+) %\\)$").matchEntire(text)?.let {
        return "${it.groupValues[1]} из ${it.groupValues[2]} пакетов (${it.groupValues[3]}%)"
    }
    cachedRegex("^Last scan (.+) · database (.+)$").matchEntire(text)?.let {
        return context.getString(R.string.home_last_scan, it.groupValues[1], it.groupValues[2])
    }
    cachedRegex("^Undo: (.+)$").matchEntire(text)?.let {
        return "Восстановить: ${it.groupValues[1]}"
    }
    cachedRegex("^Origin: (.+) · via (.+)$").matchEntire(text)?.let {
        return "Источник: ${it.groupValues[1]} · способ: ${it.groupValues[2]}"
    }
    cachedRegex("^(\\d+) of (\\d+) changes applied$").matchEntire(text)?.let {
        return "${it.groupValues[1]} из ${it.groupValues[2]} изменений применено"
    }
    cachedRegex("^Running as (root|ADB \\(shell\\))\\.$").matchEntire(text)?.let {
        return if (it.groupValues[1] == "root") "Работает с root-доступом." else "Работает от имени ADB (shell)."
    }
    return text
}

/** Text wrapper that resolves known English UI strings from the active Android locale. */
@Composable
fun Text(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = LocalTextStyle.current,
) {
    MaterialText(
        text = translated(text),
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        letterSpacing = letterSpacing,
        textDecoration = textDecoration,
        textAlign = textAlign,
        lineHeight = lineHeight,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
        onTextLayout = onTextLayout,
        style = style,
    )
}

@Composable
fun Text(
    text: AnnotatedString,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = LocalTextStyle.current,
) {
    MaterialText(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        letterSpacing = letterSpacing,
        textDecoration = textDecoration,
        textAlign = textAlign,
        lineHeight = lineHeight,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
        onTextLayout = onTextLayout,
        style = style,
    )
}
