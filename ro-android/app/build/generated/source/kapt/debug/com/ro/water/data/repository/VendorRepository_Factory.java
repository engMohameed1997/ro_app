package com.ro.water.data.repository;

import com.ro.water.data.api.RoApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class VendorRepository_Factory implements Factory<VendorRepository> {
  private final Provider<RoApiService> apiServiceProvider;

  public VendorRepository_Factory(Provider<RoApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public VendorRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static VendorRepository_Factory create(Provider<RoApiService> apiServiceProvider) {
    return new VendorRepository_Factory(apiServiceProvider);
  }

  public static VendorRepository newInstance(RoApiService apiService) {
    return new VendorRepository(apiService);
  }
}
