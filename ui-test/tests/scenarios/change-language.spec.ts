import { TestConfig } from "../config/test.config";
import { expect, test } from "../fixtures/testFixtures";

test.describe('Language Selection and Verification', () => {

    test('Change language to Bulgarian and English', async ({ page, homePage, utils }) => {
        test.setTimeout(TestConfig.timeouts.testTimeout);
        await utils.goto(TestConfig.baseUrlEn);
        await utils.waitForNetworkIdle();
        await utils.handleCookieBanner();

        await homePage.selectCountry(TestConfig.countries.bulgaria);
        await expect(page).toHaveURL(TestConfig.baseUrlBg);
        await utils.waitForPageLoad();

        await utils.closeDialogIfVisible();

        await homePage.selectLanguage(TestConfig.languageCodes.english);
        expect(await utils.getHtmlLangAttribute()).toBe(TestConfig.languages.english);
        expect(await utils.currentUrl()).toBe(TestConfig.baseUrlEn);
        await homePage.checkAboutUsContent(TestConfig.aboutUsText.en);

        await utils.waitForPageLoad();
        await homePage.selectLanguage(TestConfig.languageCodes.bulgarian);
        expect(await utils.getHtmlLangAttribute()).toBe(TestConfig.languages.bulgarian);
        await homePage.checkAboutUsContent(TestConfig.aboutUsText.bg);
        expect(await utils.currentUrl()).toBe(TestConfig.baseUrlBg);
    })
});