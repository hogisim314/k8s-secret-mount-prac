package org.example.secretspring;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link SecretController}.
 */
@Generated
public class SecretController__TestContext001_BeanDefinitions {
  /**
   * Get the bean definition for 'secretController'.
   */
  public static BeanDefinition getSecretControllerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SecretController.class);
    InstanceSupplier<SecretController> instanceSupplier = InstanceSupplier.using(SecretController::new);
    instanceSupplier = instanceSupplier.andThen(SecretController__TestContext001_Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
