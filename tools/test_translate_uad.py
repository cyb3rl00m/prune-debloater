import unittest

from translate_uad import translate_description


class TranslationProtectionTest(unittest.TestCase):
    def test_urls_commands_and_package_ids_are_preserved(self):
        inline_code = chr(96) + "adb shell pm enable com.google.android.as" + chr(96)
        source = (
            "Open " + inline_code + " or visit "
            "https://example.com/help. Package: com.google.android.as"
        )

        translated = translate_description(source, lambda value: value)

        self.assertEqual(source, translated)

    def test_translation_is_applied_around_protected_tokens(self):
        inline_code = chr(96) + "adb shell pm enable com.example.app" + chr(96)
        source = "Restore the app with " + inline_code + "."
        translated = translate_description(
            source,
            lambda value: value.replace(
                "Restore the app with", "Восстанови приложение командой"
            ),
        )

        self.assertIn("Восстанови приложение командой", translated)
        self.assertIn(inline_code, translated)

    def test_missing_protected_token_rejects_bad_translation(self):
        inline_code = chr(96) + "adb shell pm enable com.example.app" + chr(96)
        source = "Run " + inline_code + "."
        with self.assertRaises(ValueError):
            translate_description(source, lambda value: "Потерянная команда")


if __name__ == "__main__":
    unittest.main()
