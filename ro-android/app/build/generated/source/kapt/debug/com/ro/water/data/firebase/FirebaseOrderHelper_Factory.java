package com.ro.water.data.firebase;

import com.google.firebase.database.FirebaseDatabase;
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
public final class FirebaseOrderHelper_Factory implements Factory<FirebaseOrderHelper> {
  private final Provider<FirebaseDatabase> databaseProvider;

  public FirebaseOrderHelper_Factory(Provider<FirebaseDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public FirebaseOrderHelper get() {
    return newInstance(databaseProvider.get());
  }

  public static FirebaseOrderHelper_Factory create(Provider<FirebaseDatabase> databaseProvider) {
    return new FirebaseOrderHelper_Factory(databaseProvider);
  }

  public static FirebaseOrderHelper newInstance(FirebaseDatabase database) {
    return new FirebaseOrderHelper(database);
  }
}
