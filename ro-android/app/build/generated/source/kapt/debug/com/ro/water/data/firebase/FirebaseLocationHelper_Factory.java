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
public final class FirebaseLocationHelper_Factory implements Factory<FirebaseLocationHelper> {
  private final Provider<FirebaseDatabase> databaseProvider;

  public FirebaseLocationHelper_Factory(Provider<FirebaseDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public FirebaseLocationHelper get() {
    return newInstance(databaseProvider.get());
  }

  public static FirebaseLocationHelper_Factory create(Provider<FirebaseDatabase> databaseProvider) {
    return new FirebaseLocationHelper_Factory(databaseProvider);
  }

  public static FirebaseLocationHelper newInstance(FirebaseDatabase database) {
    return new FirebaseLocationHelper(database);
  }
}
