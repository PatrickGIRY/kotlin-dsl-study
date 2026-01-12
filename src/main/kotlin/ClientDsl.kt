package study

import study.koltin.dsl.model.Client

fun Client.print(): String {
    return this.bluesky().handle() + " " + this.company().name()
}