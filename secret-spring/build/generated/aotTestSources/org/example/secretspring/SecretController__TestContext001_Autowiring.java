package org.example.secretspring;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link SecretController}.
 */
@Generated
public class SecretController__TestContext001_Autowiring {
  /**
   * Apply the autowiring.
   */
  public static SecretController apply(RegisteredBean registeredBean, SecretController instance) {
    AutowiredFieldValueResolver.forRequiredField("dbPassword").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
