package io.github.cyb3rl00m.prune.ui.localization

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.cyb3rl00m.prune.R
import io.github.cyb3rl00m.prune.core.optimize.OptimizationSection

/**
 * Resource-backed labels for values that belong to the domain model.
 *
 * Keep UI wording out of the optimizer and classifier. The model exposes stable enum values;
 * this file resolves them into the active Android locale.
 */
@StringRes
private fun OptimizationSection.titleRes(): Int = when (this) {
    OptimizationSection.ANIMATIONS -> R.string.opt_animations_title
    OptimizationSection.DISPLAY -> R.string.opt_display_title
    OptimizationSection.BACKGROUND -> R.string.opt_background_title
    OptimizationSection.BATTERY_EXEMPTIONS -> R.string.opt_battery_title
    OptimizationSection.PERMISSIONS -> R.string.opt_permissions_title
    OptimizationSection.NOTIFICATIONS -> R.string.opt_notifications_title
    OptimizationSection.STORAGE -> R.string.opt_storage_title
    OptimizationSection.RESOURCES -> R.string.opt_resources_title
    OptimizationSection.COMPILATION -> R.string.opt_compilation_title
}

@StringRes
private fun OptimizationSection.whyRes(): Int = when (this) {
    OptimizationSection.ANIMATIONS -> R.string.opt_animations_why
    OptimizationSection.DISPLAY -> R.string.opt_display_why
    OptimizationSection.BACKGROUND -> R.string.opt_background_why
    OptimizationSection.BATTERY_EXEMPTIONS -> R.string.opt_battery_why
    OptimizationSection.PERMISSIONS -> R.string.opt_permissions_why
    OptimizationSection.NOTIFICATIONS -> R.string.opt_notifications_why
    OptimizationSection.STORAGE -> R.string.opt_storage_why
    OptimizationSection.RESOURCES -> R.string.opt_resources_why
    OptimizationSection.COMPILATION -> R.string.opt_compilation_why
}

@StringRes
private fun OptimizationSection.requirementRes(): Int = when (this) {
    OptimizationSection.ANIMATIONS -> R.string.opt_animations_requirement
    OptimizationSection.DISPLAY -> R.string.opt_display_requirement
    OptimizationSection.BACKGROUND -> R.string.opt_background_requirement
    OptimizationSection.BATTERY_EXEMPTIONS -> R.string.opt_battery_requirement
    OptimizationSection.PERMISSIONS -> R.string.opt_permissions_requirement
    OptimizationSection.NOTIFICATIONS -> R.string.opt_notifications_requirement
    OptimizationSection.STORAGE -> R.string.opt_storage_requirement
    OptimizationSection.RESOURCES -> R.string.opt_resources_requirement
    OptimizationSection.COMPILATION -> R.string.opt_compilation_requirement
}

@Composable
fun OptimizationSection.localizedTitle(): String = stringResource(titleRes())

@Composable
fun OptimizationSection.localizedWhy(): String = stringResource(whyRes())

@Composable
fun OptimizationSection.localizedRequirement(): String = stringResource(requirementRes())

/** Labels returned by Android's package-category queries, mapped by stable category name. */
@Composable
fun localizedDuplicateCategory(name: String): String {
    return when (name) {
        "Browsers" -> stringResource(R.string.duplicate_browsers)
        "Galleries" -> stringResource(R.string.duplicate_galleries)
        "Music players" -> stringResource(R.string.duplicate_music_players)
        "Calculators" -> stringResource(R.string.duplicate_calculators)
        "Calendars" -> stringResource(R.string.duplicate_calendars)
        "Email apps" -> stringResource(R.string.duplicate_email_apps)
        "Messaging (SMS) apps" -> stringResource(R.string.duplicate_messaging_apps)
        "Contacts apps" -> stringResource(R.string.duplicate_contacts_apps)
        "Maps" -> stringResource(R.string.duplicate_maps)
        "File managers" -> stringResource(R.string.duplicate_file_managers)
        "App stores" -> stringResource(R.string.duplicate_app_stores)
        "Video players" -> stringResource(R.string.duplicate_video_players)
        "Cameras" -> stringResource(R.string.duplicate_cameras)
        "Keyboards" -> stringResource(R.string.duplicate_keyboards)
        else -> name
    }
}

/** Permission labels from Android's permission inventory, resolved as complete phrases. */
@Composable
fun localizedPermissionLabel(label: String): String {
    return when (label) {
        "precise location" -> stringResource(R.string.permission_precise_location)
        "approximate location" -> stringResource(R.string.permission_approx_location)
        "background location" -> stringResource(R.string.permission_background_location)
        "camera" -> stringResource(R.string.permission_camera)
        "microphone" -> stringResource(R.string.permission_microphone)
        "contacts" -> stringResource(R.string.permission_contacts)
        "edit contacts" -> stringResource(R.string.permission_edit_contacts)
        "calendar" -> stringResource(R.string.permission_calendar)
        "read SMS" -> stringResource(R.string.permission_read_sms)
        "send SMS" -> stringResource(R.string.permission_send_sms)
        "receive SMS" -> stringResource(R.string.permission_receive_sms)
        "call log" -> stringResource(R.string.permission_call_log)
        "make calls" -> stringResource(R.string.permission_make_calls)
        "phone state" -> stringResource(R.string.permission_phone_state)
        "body sensors" -> stringResource(R.string.permission_body_sensors)
        "physical activity" -> stringResource(R.string.permission_physical_activity)
        "photos" -> stringResource(R.string.permission_photos)
        "videos" -> stringResource(R.string.permission_videos)
        "music and audio" -> stringResource(R.string.permission_music)
        "files and media" -> stringResource(R.string.permission_files)
        "nearby devices" -> stringResource(R.string.permission_nearby_devices)
        "nearby Wi-Fi devices" -> stringResource(R.string.permission_nearby_wifi)
        "notifications" -> stringResource(R.string.permission_notifications)
        else -> label
    }
}
