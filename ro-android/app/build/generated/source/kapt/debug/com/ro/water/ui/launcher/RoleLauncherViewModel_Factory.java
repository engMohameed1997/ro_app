package com.ro.water.ui.launcher;

import com.ro.water.data.api.RoApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class RoleLauncherViewModel_Factory implements Factory<RoleLauncherViewModel> {
  private final Provider<RoApiService> apiServiceProvider;

  public RoleLauncherViewModel_Factory(Provider<RoApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public RoleLauncherViewModel get() {
    return newInstance(apiServiceProvider.get());
  }

  public static RoleLauncherViewModel_Factory create(Provider<RoApiService> apiServiceProvider) {
    return new RoleLauncherViewModel_Factory(apiServiceProvider);
  }

  public static RoleLauncherViewModel newInstance(RoApiService apiService) {
    return new RoleLauncherViewModel(apiService);
  }
}
