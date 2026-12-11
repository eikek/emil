package emil.javamail

import jakarta.mail.{Folder, Store, Transport}
import org.eclipse.angus.mail.imap.{IMAPFolder, IMAPStore}

package object internal {
  type JavaMailConnection =
    JavaMailConnectionGeneric[Store, Transport, Folder]

  type JavaMailImapConnection =
    JavaMailConnectionGeneric[IMAPStore, Transport, IMAPFolder]
}
