/*
 *    Calendula - An assistant for personal medication management.
 *    Copyright (C) 2014-2018 CiTIUS - University of Santiago de Compostela
 *
 *    Calendula is free software; you can redistribute it and/or modify
 *    it under the terms of the GNU General Public License as published by
 *    the Free Software Foundation; either version 3 of the License, or
 *    (at your option) any later version.
 */

package es.usc.citius.servando.calendula.util;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class HttpDownloadUtilTest {

    @Test
    public void recognizesAllSupportedRedirectStatusCodes() {
        assertTrue(HttpDownloadUtil.isRedirect(301));
        assertTrue(HttpDownloadUtil.isRedirect(302));
        assertTrue(HttpDownloadUtil.isRedirect(303));
        assertTrue(HttpDownloadUtil.isRedirect(307));
        assertTrue(HttpDownloadUtil.isRedirect(308));
    }

    @Test
    public void rejectsNullDownloadDestinationWithoutCrashing() {
        assertFalse(HttpDownloadUtil.downloadFile(null, null, null));
    }

    @Test
    public void rejectsNullOrEmptyTextDownloadArguments() {
        assertNull(HttpDownloadUtil.downloadFileToText(null, null));
        assertNull(HttpDownloadUtil.downloadFileToText(null, ""));
    }

    @Test
    public void rejectsNonRedirectStatusCodes() {
        assertFalse(HttpDownloadUtil.isRedirect(200));
        assertFalse(HttpDownloadUtil.isRedirect(300));
        assertFalse(HttpDownloadUtil.isRedirect(304));
        assertFalse(HttpDownloadUtil.isRedirect(404));
    }
}
