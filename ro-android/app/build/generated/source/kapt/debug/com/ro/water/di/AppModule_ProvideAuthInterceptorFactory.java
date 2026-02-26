package com.ro.water.di;

import com.google.firebase.auth.FirebaseAuth;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.Interceptor;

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
public final class AppModule_ProvideAuthInterceptorFactory implements Factory<Interceptor> {
  private final Provider<FirebaseAuth> firebaseAuthProvider;

  public AppModule_ProvideAuthInterceptorFactory(Provider<FirebaseAuth> firebaseAuthProvider) {
    this.firebaseAuthProvider = firebaseAuthProvider;
  }

  @Override
  public Interceptor get() {
    return provideAuthInterceptor(firebaseAuthProvider.get());
  }

  public static AppModule_ProvideAuthInterceptorFactory create(
      Provider<FirebaseAuth> firebaseAuthProvider) {
    return new AppModule_ProvideAuthInterceptorFactory(firebaseAuthProvider);
  }

  public static Interceptor provideAuthInterceptor(FirebaseAuth firebaseAuth) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideAuthInterceptor(firebaseAuth));
  }
}
