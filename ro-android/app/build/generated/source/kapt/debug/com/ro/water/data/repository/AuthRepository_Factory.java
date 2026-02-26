package com.ro.water.data.repository;

import com.google.firebase.auth.FirebaseAuth;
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
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<FirebaseAuth> firebaseAuthProvider;

  private final Provider<RoApiService> apiServiceProvider;

  public AuthRepository_Factory(Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<RoApiService> apiServiceProvider) {
    this.firebaseAuthProvider = firebaseAuthProvider;
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(firebaseAuthProvider.get(), apiServiceProvider.get());
  }

  public static AuthRepository_Factory create(Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<RoApiService> apiServiceProvider) {
    return new AuthRepository_Factory(firebaseAuthProvider, apiServiceProvider);
  }

  public static AuthRepository newInstance(FirebaseAuth firebaseAuth, RoApiService apiService) {
    return new AuthRepository(firebaseAuth, apiService);
  }
}
