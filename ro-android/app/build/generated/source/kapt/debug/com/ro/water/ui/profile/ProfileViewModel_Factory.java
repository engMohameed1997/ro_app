package com.ro.water.ui.profile;

import com.ro.water.data.api.RoApiService;
import com.ro.water.data.repository.AuthRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<RoApiService> apiServiceProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public ProfileViewModel_Factory(Provider<RoApiService> apiServiceProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(apiServiceProvider.get(), authRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<RoApiService> apiServiceProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new ProfileViewModel_Factory(apiServiceProvider, authRepositoryProvider);
  }

  public static ProfileViewModel newInstance(RoApiService apiService,
      AuthRepository authRepository) {
    return new ProfileViewModel(apiService, authRepository);
  }
}
