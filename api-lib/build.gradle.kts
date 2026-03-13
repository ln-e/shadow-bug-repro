// This module has an 'api' source set (from root config) but
// NO Java sources in src/api/java/, so build/classes/java/api
// is never created by the compiler.
//
// src/api/kotlin/ could have Kotlin files, producing only
// build/classes/kotlin/api — but build/classes/java/api stays missing.
