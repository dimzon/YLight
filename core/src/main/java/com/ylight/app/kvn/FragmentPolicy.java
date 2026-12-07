/* YLight DPI-bypass module ("KVN"), licensed GPL-3.0 (see LICENSE).
 */
package com.ylight.app.kvn;

import java.net.InetAddress;

/** Decides whether a given connection needs ClientHello fragmentation. */
public interface FragmentPolicy {
    boolean shouldFragment(InetAddress remoteAddress);
}
