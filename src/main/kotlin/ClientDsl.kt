package study

import study.koltin.dsl.model.Client

val Client.print: String
    get() = "${bluesky().handle()} ${company().name()}"