/*
 * Copyright (C) 2014-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.masterdata;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Test class for class {@link CMasterdataVersion}.
 *
 * @author Philip Helger
 */
public final class CMasterdataVersionTest
{
  @Test
  public void testBasic ()
  {
    assertNotNull (CMasterdataVersion.BUILD_VERSION);
    assertNotEquals ("undefined", CMasterdataVersion.BUILD_VERSION);
    assertFalse (CMasterdataVersion.BUILD_VERSION.contains ("${"));
    assertNotNull (CMasterdataVersion.BUILD_TIMESTAMP);
    assertNotEquals ("undefined", CMasterdataVersion.BUILD_TIMESTAMP);
    assertFalse (CMasterdataVersion.BUILD_TIMESTAMP.contains ("${"));
  }
}
