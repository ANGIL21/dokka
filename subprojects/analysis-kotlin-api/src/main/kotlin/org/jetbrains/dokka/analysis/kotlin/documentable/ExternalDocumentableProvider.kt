/*
 * Copyright 2014-2023 JetBrains s.r.o. Use of this source code is governed by the Apache 2.0 license.
 */

package org.jetbrains.dokka.analysis.kotlin.documentable

import org.jetbrains.dokka.DokkaConfiguration.DokkaSourceSet
import org.jetbrains.dokka.links.DRI
import org.jetbrains.dokka.model.DClasslike

/**
 * TODO [external-documentable-provider] add documentation
 */
public interface ExternalDocumentableProvider {

    /**
     * TODO [external-documentable-provider] add documentation
     */
    public fun findClasslike(dri: DRI, sourceSet: DokkaSourceSet): DClasslike?
}
