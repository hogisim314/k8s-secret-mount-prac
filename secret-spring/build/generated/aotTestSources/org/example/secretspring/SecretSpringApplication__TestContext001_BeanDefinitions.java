package org.example.secretspring;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link SecretSpringApplication}.
 */
@Generated
public class SecretSpringApplication__TestContext001_BeanDefinitions {
  /**
   * Get the bean definition for 'secretSpringApplication'.
   */
  public static BeanDefinition getSecretSpringApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SecretSpringApplication.class);
    beanDefinition.setInstanceSupplier(SecretSpringApplication::new);
    return beanDefinition;
  }
}
