package com.alibaba.jvm.sandbox.qatest.core.mock;

import com.alibaba.jvm.sandbox.api.JvmSandboxModule;
import com.alibaba.jvm.sandbox.core.manager.ProviderManager;

import java.io.File;

public class EmptyProviderManager implements ProviderManager {
    @Override
    public void loading(File moduleJarFile) throws Throwable {

    }

    @Override
    public void loading(String uniqueId, Class moduleClass, JvmSandboxModule jvmSandboxModule, File moduleJarFile, ClassLoader moduleClassLoader) throws Throwable {

    }
}
