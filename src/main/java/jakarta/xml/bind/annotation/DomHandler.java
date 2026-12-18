/*
 * Copyright (c) 2005, 2021 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v. 1.0, which is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

package jakarta.xml.bind.annotation;

/** Mock for the purpose of J2CL compilation */
/**
 * Converts an element (and its descendants) from/to DOM (or similar) representation.
 *
 * <p>Implementations of this interface are used in conjunction with {@link XmlAnyElement}. The
 * conversion methods of the Jakarta XML Binding API depend on {@code javax.xml.transform}, which is
 * not available in GWT and J2CL, so this type only keeps the type parameters.
 *
 * @param <ElementT> the element type of the DOM tree
 * @param <ResultT> the result type the unmarshaller produces
 */
public interface DomHandler<ElementT, ResultT> {}
