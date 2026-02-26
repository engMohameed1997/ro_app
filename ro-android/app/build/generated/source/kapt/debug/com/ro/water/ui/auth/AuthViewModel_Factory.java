package com.ro.water.ui.auth;

import com.google.firebase.auth.FirebaseAuth;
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<FirebaseAuth> firebaseAuthProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public AuthViewModel_Factory(Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.firebaseAuthProvider = firebaseAuthProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(firebaseAuthProvider.get(), authRepositoryProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new AuthViewModel_Factory(firebaseAuthProvider, authRepositoryProvider);
  }

  public static AuthViewModel newInstance(FirebaseAuth firebaseAuth,
      AuthRepository authRepository) {
    return new AuthViewModel(firebaseAuth, authRepository);
  }
}
