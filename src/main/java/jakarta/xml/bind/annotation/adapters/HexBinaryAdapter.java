/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation. All rights reserved.
 * Copyright (c) 2004, 2024 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v. 1.0, which is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

package jakarta.xml.bind.annotation.adapters;

/**
 * {@link XmlAdapter} for {@code xs:hexBinary}.
 *
 * <p>This {@link XmlAdapter} binds {@code byte[]} to the hexBinary representation in XML.
 *
 * <p>The Jakarta XML Binding API delegates to {@code DatatypeConverter}, which is not available in
 * GWT and J2CL, so the conversion is done here.
 */
public final class HexBinaryAdapter extends XmlAdapter<String, byte[]> {

  private static final char[] HEX_CODE = "0123456789ABCDEF".toCharArray();

  public HexBinaryAdapter() {}

  @Override
  public byte[] unmarshal(String s) {
    if (s == null) {
      return null;
    }
    return parseHexBinary(s.trim());
  }

  @Override
  public String marshal(byte[] bytes) {
    if (bytes == null) {
      return null;
    }
    StringBuilder r = new StringBuilder(bytes.length * 2);
    for (byte b : bytes) {
      r.append(HEX_CODE[(b >> 4) & 0xF]);
      r.append(HEX_CODE[b & 0xF]);
    }
    return r.toString();
  }

  private static byte[] parseHexBinary(String s) {
    final int len = s.length();

    // "111" is not a valid hex encoding.
    if (len % 2 != 0) {
      throw new IllegalArgumentException("hexBinary needs to be even-length: " + s);
    }

    byte[] out = new byte[len / 2];
    for (int i = 0; i < len; i += 2) {
      int h = hexToBin(s.charAt(i));
      int l = hexToBin(s.charAt(i + 1));
      if (h == -1 || l == -1) {
        throw new IllegalArgumentException("contains illegal character for hexBinary: " + s);
      }
      out[i / 2] = (byte) (h * 16 + l);
    }
    return out;
  }

  private static int hexToBin(char ch) {
    if ('0' <= ch && ch <= '9') {
      return ch - '0';
    }
    if ('A' <= ch && ch <= 'F') {
      return ch - 'A' + 10;
    }
    if ('a' <= ch && ch <= 'f') {
      return ch - 'a' + 10;
    }
    return -1;
  }
}
