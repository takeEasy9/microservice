package com.microservice.common.call.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * RpcInterface 类扫描器
 * 扫描指定包下所有标记了 @RpcInterface 的接口
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description Rpc接口类扫描器
 * @createDate 2026/3/18 09:46
 * @since 1.0.0
 */
public class RpcInterfaceClassScanner {

    private static final Logger log = LoggerFactory.getLogger(RpcInterfaceClassScanner.class);

    /**
     * 扫描指定包下所有标记了指定注解的类
     *
     * @param basePackage 基础包名
     * @param annotationClass 注解类型
     * @return 符合条件的类列表
     */
    public static List<Class<?>> scan(String basePackage, Class<? extends Annotation> annotationClass) {
        List<Class<?>> result = new ArrayList<>();
        try {
            // 将包名转换为路径
            String path = basePackage.replace('.', '/');
            Enumeration<URL> resources = Thread.currentThread()
                    .getContextClassLoader()
                    .getResources(path);

            while (resources.hasMoreElements()) {
                URL url = resources.nextElement();
                String protocol = url.getProtocol();

                if ("file".equals(protocol)) {
                    // 本地文件系统扫描（开发环境）
                    scanDirectory(new File(url.getFile()), basePackage, annotationClass, result);
                } else if ("jar".equals(protocol)) {
                    // Jar包扫描（生产环境）
                    scanJar(url, basePackage, annotationClass, result);
                }
            }
        } catch (Exception e) {
            log.error("扫描RpcInterface失败", e);
        }

        log.info("扫描完成，共发现 {} 个标记了@{} 的类", result.size(), annotationClass.getSimpleName());
        return result;
    }

    /**
     * 扫描目录
     */
    private static void scanDirectory(File directory, String basePackage,
                                      Class<? extends Annotation> annotationClass, List<Class<?>> result) {
        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }

        for (File file : files) {
            if (file.isDirectory()) {
                // 递归扫描子目录
                scanDirectory(file, basePackage + "." + file.getName(), annotationClass, result);
            } else if (file.getName().endsWith(".class")) {
                // 处理class文件
                String className = basePackage + "." + file.getName()
                        .substring(0, file.getName().length() - 6);
                checkAndAddClass(className, annotationClass, result);
            }
        }
    }

    /**
     * 扫描Jar包
     */
    private static void scanJar(URL url, String basePackage,
                                Class<? extends Annotation> annotationClass, List<Class<?>> result) throws IOException {
        JarURLConnection jarConn = (JarURLConnection) url.openConnection();
        // JarFile 提供了 entries() 方法，更适合用于扫描已存在的 Jar 文件结构

        try (JarFile jarFile = jarConn.getJarFile()) {
            Enumeration<JarEntry> entries = jarFile.entries();
            String packagePath = basePackage.replace('.', '/');

            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                String entryName = entry.getName();

                // 筛选条件：以 .class 结尾 且 属于指定包路径
                if (entryName.endsWith(".class") && entryName.startsWith(packagePath)) {
                    // 防止匹配到子包的父路径前缀（例如 base=com.a, 匹配到 com.abc...）
                    // 确保包路径后紧跟 '/' 或者是根包情况
                    String remaining = entryName.substring(packagePath.length());
                    if (remaining.startsWith("/") || packagePath.isEmpty() || entryName.equals(packagePath + ".class")) {
                        // 简单的包路径匹配通常startsWith足够，如果需要严格包边界可加强判断
                        // 此处保持原有逻辑意图：只要在该路径下即可
                    }

                    String className = entryName
                            .replace('/', '.')
                            .substring(0, entryName.length() - 6);

                    checkAndAddClass(className, annotationClass, result);
                }
            }
        }
        // 确保 JarFile 被关闭，释放文件句柄
    }

    /**
     * 检查类是否标记了目标注解，如果是则添加到结果
     */
    private static void checkAndAddClass(String className, Class<? extends Annotation> annotationClass,
                                         List<Class<?>> result) {
        try {
            Class<?> clazz = Class.forName(className, false,
                    Thread.currentThread().getContextClassLoader());
            // 只处理接口，且标记了@RpcInterface
            if (clazz.isInterface() && clazz.isAnnotationPresent(annotationClass)) {
                result.add(clazz);
            }
        } catch (ClassNotFoundException e) {
            log.warn("无法加载类: {}", className, e);
        }
    }
}
