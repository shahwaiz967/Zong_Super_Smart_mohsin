package com.appyeditors.smartbundle.model

class Package1(
    val id: Int,
    val title1: String?,
    val shortdesc1: String?,
    validity1: String?,
    or: String?
) : PkgItem

interface PkgItem

data object AdItem : PkgItem
