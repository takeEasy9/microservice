// package com.microservice.common.call.processor;

// import com.microservice.common.call.annotation.EnableRpcCall;
// import com.microservice.common.call.annotation.RpcInterface;
// import com.microservice.common.call.feign.FeignProxyFactory;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.beans.BeansException;
// import org.springframework.beans.factory.config.BeanDefinition;
// import org.springframework.beans.factory.support.BeanDefinitionBuilder;
// import org.springframework.beans.factory.support.BeanDefinitionRegistry;
// import org.springframework.context.ApplicationContext;
// import org.springframework.context.ApplicationContextAware;
// import org.springframework.context.EnvironmentAware;
// import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
// import org.springframework.core.annotation.AnnotationAttributes;
// import org.springframework.core.env.Environment;
// import org.springframework.core.type.AnnotationMetadata;
// import org.springframework.lang.NonNull;

// import java.util.List;

/**
 * Rpc 接口扫描注册器
 * 当开启 @EnableRpcCall 时，自动扫描指定包下的 @RpcInterface 接口
 * 动态生成 Feign 代理并注册到 Spring 容器
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description Rpc接口扫描注册器
 * @createDate 2026/3/18 09:46
 * @since 1.0.0
 */
// public class RpcInterfaceScannerRegistrar implements ImportBeanDefinitionRegistrar, EnvironmentAware, ApplicationContextAware {

//     private static final Logger log = LoggerFactory.getLogger(RpcInterfaceScannerRegistrar.class);

//     private Environment environment;
//     private ApplicationContext applicationContext;

//     @Override
//     public void setEnvironment(@NonNull Environment environment) {
//         this.environment = environment;
//     }

//     @Override
//     public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
//         this.applicationContext = applicationContext;
//     }

//     @Override
//     public void registerBeanDefinitions(@NonNull AnnotationMetadata importingClassMetadata,
//                                         @NonNull BeanDefinitionRegistry registry) {
//         // 获取 @EnableRpcCall 注解属性
//         AnnotationAttributes attributes = AnnotationAttributes.fromMap(
//                 importingClassMetadata.getAnnotationAttributes(EnableRpcCall.class.getName()));

//         if (attributes == null) {
//             log.warn("未找到 @EnableRpcCall 注解属性，跳过扫描");
//             return;
//         }

//         // 获取要扫描的包
//         String[] basePackages = attributes.getStringArray("basePackages");
//         if (basePackages.length == 0) {
//             // 如果没有指定包，默认使用注解所在类的包
//             String className = importingClassMetadata.getClassName();
//             try {
//                 Class<?> clazz = Class.forName(className);
//                 basePackages = new String[]{clazz.getPackage().getName()};
//             } catch (ClassNotFoundException e) {
//                 log.error("无法获取注解所在类的包信息", e);
//                 return;
//             }
//         }

//         // 获取 FeignProxyFactory Bean
//         FeignProxyFactory proxyFactory = applicationContext.getBean(FeignProxyFactory.class);

//         // 扫描每个包
//         for (String basePackage : basePackages) {
//             log.info("开始扫描包 [{}] 下的 @RpcInterface", basePackage);
//             List<Class<?>> rpcInterfaces = RpcInterfaceClassScanner.scan(basePackage, RpcInterface.class);

//             // 为每个扫描到的 Rpc 接口创建代理并注册到 Spring 容器
//             for (Class<?> rpcInterface : rpcInterfaces) {
//                 registerRpcInterfaceProxy(rpcInterface, proxyFactory, registry);
//             }
//         }
//     }

//     /**
//      * 为 Rpc 接口创建 Feign 代理，并注册为 Spring Bean
//      *
//      * @param rpcInterface Rpc接口
//      * @param proxyFactory Feign代理工厂
//      * @param registry Bean注册器
//      */
//     private void registerRpcInterfaceProxy(Class<?> rpcInterface, FeignProxyFactory proxyFactory,
//                                            BeanDefinitionRegistry registry) {
//         RpcInterface annotation = rpcInterface.getAnnotation(RpcInterface.class);
//         if (annotation == null) {
//             return;
//         }

//         // 获取服务名称，如果为空则使用接口全限定名
//         String serviceName = annotation.serviceName();
//         if (serviceName.isEmpty()) {
//             serviceName = rpcInterface.getName();
//         }

//         // 使用 BeanDefinitionBuilder 构建 Bean 定义
//         BeanDefinitionBuilder builder = BeanDefinitionBuilder.genericBeanDefinition();
//         // 获取代理实例
//         Object proxy = proxyFactory.createProxy(rpcInterface, serviceName, annotation);
//         // 设置工厂方法返回代理
//         builder.getRawBeanDefinition().setInstanceSupplier(() -> proxy);
//         // 设置Bean类型为接口类型
//         builder.setFactoryMethod(null);
//         BeanDefinition beanDefinition = builder.getBeanDefinition();

//         // 注册到Spring容器，使用接口全限定名作为Bean名称
//         String beanName = rpcInterface.getName();
//         if (registry.containsBeanDefinition(beanName)) {
//             log.warn("Bean [{}] 已存在，跳过重复注册", beanName);
//             return;
//         }

//         registry.registerBeanDefinition(beanName, beanDefinition);
//         log.info("已注册 Rpc 接口代理 [{}] 到 Spring 容器，服务名称: [{}]",
//                 rpcInterface.getName(), serviceName);
//     }
// }
