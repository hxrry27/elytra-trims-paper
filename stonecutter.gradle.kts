plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.4"

stonecutter parameters {
    properties.tags(current.project)
}
