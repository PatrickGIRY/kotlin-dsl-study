package study

import study.koltin.dsl.model.Client

val Client.print: String
    get() =  this.bluesky().handle() + " " + this.company().name()