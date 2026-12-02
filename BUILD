load("@rules_jvm_external//:defs.bzl", "java_export")
load("@rules_java//java:defs.bzl", "java_test")

java_export(
  name = "starlark",
  maven_coordinates = "com.lapanthere:starlark:9.3.3",
  pom_template = "pom-template.xml",
  excluded_workspaces = {},
  exports = [
    "@bazel//src/main/java/net/starlark/java/annot",
    "@bazel//src/main/java/net/starlark/java/lib/json",
    "@bazel//src/main/java/net/starlark/java/eval",
    "@bazel//src/main/java/net/starlark/java/syntax"
  ],
  resources = [
    "@bazel//src/main/java/net/starlark/java/eval:cpu_profiler"
  ]
)

java_test(
  name = "starlark_test",
  size = "small",
  srcs = ["StarlarkTest.java"],
  test_class = "StarlarkTest",
  deps = [
    ":starlark-lib",
    "@maven//:junit_junit",
  ],
)
