package com.ro.water.ui.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.ro.water.data.repository.AuthRepository;
import com.ro.water.data.repository.VendorRepository;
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
public final class RoleSelectionViewModel_Factory implements Factory<RoleSelectionViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<VendorRepository> vendorRepositoryProvider;

  private final Provider<FirebaseAuth> firebaseAuthProvider;

  public RoleSelectionViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<VendorRepository> vendorRepositoryProvider,
      Provider<FirebaseAuth> firebaseAuthProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.vendorRepositoryProvider = vendorRepositoryProvider;
    this.firebaseAuthProvider = firebaseAuthProvider;
  }

  @Override
  public RoleSelectionViewModel get() {
    return newInstance(authRepositoryProvider.get(), vendorRepositoryProvider.get(), firebaseAuthProvider.get());
  }

  public static RoleSelectionViewModel_Factory create(
      Provider<AuthRepository> authRepositoryProvider,
      Provider<VendorRepository> vendorRepositoryProvider,
      Provider<FirebaseAuth> firebaseAuthProvider) {
    return new RoleSelectionViewModel_Factory(authRepositoryProvider, vendorRepositoryProvider, firebaseAuthProvider);
  }

  public static RoleSelectionViewModel newInstance(AuthRepository authRepository,
      VendorRepository vendorRepository, FirebaseAuth firebaseAuth) {
    return new RoleSelectionViewModel(authRepository, vendorRepository, firebaseAuth);
  }
}
