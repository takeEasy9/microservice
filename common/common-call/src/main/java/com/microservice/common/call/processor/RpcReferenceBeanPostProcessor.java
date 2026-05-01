// package com.microservice.common.call.processor;

// import com.microservice.common.call.annotation.RpcInterface;
// import com.microservice.common.call.annotation.RpcReference;
// import com.microservice.common.call.feign.FeignProxyFactory;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.beans.BeansException;
// import org.springframework.beans.factory.config.BeanPostProcessor;
// import org.springframework.context.ApplicationContext;
// import org.springframework.context.ApplicationContextAware;
// import org.springframework.lang.NonNull;

// import java.lang.reflect.Field;

/**
 * RpcReference 注解处理器
 * 在 Bean 初始化后，扫描所有字段，对标记了 @RpcReference 的字段进行注入
 * 自动创建 Feign 代理并设置到字段中
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description RpcReference字段注入处理器
 * @createDate 2026/3/18 09:46
 * @since 1.0.0
 */
// public class RpcReferenceBeanPostProcessor implements BeanPostProcessor, ApplicationContextAware {

//     private static final Logger log = LoggerFactory.getLogger(RpcReferenceBeanPostProcessor.class);

//     private ApplicationContext applicationContext;

//     @Override
//     public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
//         this.applicationContext = applicationContext;
//     }

//     @Override
//     public Object postProcessBeforeInitialization(@NonNull Object bean, @NonNull String beanName) throws BeansException {
//         // 在Bean初始化前处理，此时还没完成属性填充，可以直接注入
//         Class<?> clazz = bean.getClass();
//         // 遍历所有字段，包括父类
//         while (clazz != null) {
//             processFields(bean, clazz.getDeclaredFields());
//             clazz = clazz.getSuperclass();
//         }
//         return bean;
//     }

//     @Override
//     public Object postProcessAfterInitialization(@NonNull Object bean, @NonNull String beanName) throws BeansException {
//         return bean;
//     }

//     /**
//      * 处理所有字段，找到 @RpcReference 注解并注入
//      */
//     private void processFields(Object bean, Field[] fields) {
//         for (Field field : fields) {
//             RpcReference annotation = field.getAnnotation(RpcReference.class);
//             if (annotation == null) {
//                 continue;
//             }

//             Class<?> fieldType = field.getType();
//             if (!fieldType.isInterface()) {
//                 log.warn("@RpcReference 只能标注在接口类型上，字段 [{}] 类型 [{}] 不是接口，跳过注入",
//                         field.getName(), fieldType.getName());
//                 continue;
//             }

//             try {
//                 injectRpcReference(bean, field, annotation, fieldType);
//             } catch (Exception e) {
//                 log.error("注入 @RpcReference 失败，字段 [{}] 类型 [{}]",
//                         field.getName(), fieldType.getName(), e);
//             }
//         }
//     }

//     /**
//      * 注入 Rpc 代理到字段
//      *
//      * @param bean 目标Bean
//      * @param field 目标字段
//      * @param annotation @RpcReference注解
//      * @param rpcInterface Rpc接口类型
//      */
//     private void injectRpcReference(Object bean, Field field, RpcReference annotation, Class<?> rpcInterface)
//             throws IllegalAccessException {
//         // 获取服务名称
//         String serviceName = annotation.serviceName();
//         if (serviceName.isEmpty()) {
//             // 如果没指定serviceName，尝试从接口上找@RpcInterface注解
//             RpcInterface rpcInterfaceAnnotation = rpcInterface.getAnnotation(RpcInterface.class);
//             if (rpcInterfaceAnnotation != null && !rpcInterfaceAnnotation.serviceName().isEmpty()) {
//                 serviceName = rpcInterfaceAnnotation.serviceName();
//             } else {
//                 // 还是为空，使用接口全限定名
//                 serviceName = rpcInterface.getName();
//             }
//         }

//         // 先尝试从Spring容器中获取已经注册的代理
//         Object proxy = null;
//         try {
//             proxy = applicationContext.getBean(rpcInterface.getName());
//         } catch (Exception e) {
//             // 如果容器中没有，说明没有走自动扫描，这里动态创建
//             log.debug("Spring容器中未找到 [{}] 的代理，动态创建", rpcInterface.getName());
//         }

//         // 如果容器中没有，动态创建
//         if (proxy == null) {
//             FeignProxyFactory proxyFactory = applicationContext.getBean(FeignProxyFactory.class);
//             RpcInterface rpcInterfaceAnnotation = rpcInterface.getAnnotation(RpcInterface.class);
//             proxy = proxyFactory.createProxy(rpcInterface, serviceName, rpcInterfaceAnnotation);
//         }

//         // 强制可访问，注入代理
//         field.setAccessible(true);
//         field.set(bean, proxy);
//         log.info("成功注入 @RpcReference，类型 [{}]，服务名称 [{}]，目标Bean [{}]",
//                 rpcInterface.getName(), serviceName, bean.getClass().getName());
//     }
// }
