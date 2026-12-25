/*
 *    Calendula - An assistant for personal medication management.
 *    Copyright (C) 2014-2018 CiTIUS - University of Santiago de Compostela
 */

package es.usc.citius.servando.calendula.activities;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 27)
public class WebViewActivityTest {

    private static final String ORIGINAL_URL = "https://example.com/app";

    @Test
    public void acceptsTheRequestedUrlAndValidSubUrls() {
        assertTrue(WebViewActivity.isRequestedUrlOrSubUrl(
                ORIGINAL_URL, ORIGINAL_URL));
        assertTrue(WebViewActivity.isRequestedUrlOrSubUrl(
                ORIGINAL_URL, "https://example.com/app/page"));
        assertTrue(WebViewActivity.isRequestedUrlOrSubUrl(
                ORIGINAL_URL, "https://example.com/app?section=1"));
        assertTrue(WebViewActivity.isRequestedUrlOrSubUrl(
                ORIGINAL_URL, "https://example.com/app#section"));
    }

    @Test
    public void rejectsLookalikeUrlsAndNullValues() {
        assertFalse(WebViewActivity.isRequestedUrlOrSubUrl(
                ORIGINAL_URL, "https://example.com/application"));
        assertFalse(WebViewActivity.isRequestedUrlOrSubUrl(
                ORIGINAL_URL, "https://example.com/app.evil"));
        assertFalse(WebViewActivity.isRequestedUrlOrSubUrl(
                ORIGINAL_URL, "https://evil.example/https://example.com/app"));
        assertFalse(WebViewActivity.isRequestedUrlOrSubUrl(ORIGINAL_URL, null));
        assertFalse(WebViewActivity.isRequestedUrlOrSubUrl(null, ORIGINAL_URL));
    }
}
