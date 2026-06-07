/*******************************************************************************
 * Copyright (c) 2026 Eclipse RDF4J contributors.
 *
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Distribution License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 *******************************************************************************/
package org.eclipse.rdf4j.federated.endpoint.provider;

import static org.assertj.core.api.Assertions.assertThat;

import org.eclipse.rdf4j.federated.util.Vocabulary.FEDX;
import org.eclipse.rdf4j.federated.util.Vocabulary.SD;
import org.eclipse.rdf4j.model.IRI;
import org.eclipse.rdf4j.model.Model;
import org.eclipse.rdf4j.model.util.ModelBuilder;
import org.eclipse.rdf4j.model.util.Values;
import org.junit.jupiter.api.Test;

/**
 * Tests that {@code fedx:writable} is read from a configuration graph for all federation member types, not just
 * {@link NativeRepositoryInformation}.
 */
public class RepositoryInformationWritableTest {

	private static final IRI MEMBER = Values.iri("http://example.org/member");

	@Test
	public void sparqlEndpointReadsWritable() {
		Model graph = new ModelBuilder().subject(MEMBER)
				.add(SD.ENDPOINT, "http://example.org/sparql")
				.add(FEDX.WRITABLE, true)
				.build();
		assertThat(new SPARQLRepositoryInformation(graph, MEMBER).isWritable()).isTrue();
	}

	@Test
	public void sparqlEndpointDefaultsToReadOnly() {
		Model graph = new ModelBuilder().subject(MEMBER)
				.add(SD.ENDPOINT, "http://example.org/sparql")
				.build();
		assertThat(new SPARQLRepositoryInformation(graph, MEMBER).isWritable()).isFalse();
	}

	@Test
	public void remoteRepositoryReadsWritable() {
		Model graph = new ModelBuilder().subject(MEMBER)
				.add(FEDX.REPOSITORY_SERVER, "http://example.org/rdf4j-server")
				.add(FEDX.REPOSITORY_NAME, "myRepo")
				.add(FEDX.WRITABLE, true)
				.build();
		assertThat(new RemoteRepositoryRepositoryInformation(graph, MEMBER).isWritable()).isTrue();
	}

	@Test
	public void remoteRepositoryDefaultsToReadOnly() {
		Model graph = new ModelBuilder().subject(MEMBER)
				.add(FEDX.REPOSITORY_SERVER, "http://example.org/rdf4j-server")
				.add(FEDX.REPOSITORY_NAME, "myRepo")
				.build();
		assertThat(new RemoteRepositoryRepositoryInformation(graph, MEMBER).isWritable()).isFalse();
	}

	@Test
	public void resolvableRepositoryReadsWritable() {
		Model graph = new ModelBuilder().subject(MEMBER)
				.add(FEDX.REPOSITORY_NAME, "myRepo")
				.add(FEDX.WRITABLE, true)
				.build();
		assertThat(new ResolvableRepositoryInformation(graph, MEMBER).isWritable()).isTrue();
	}

	@Test
	public void resolvableRepositoryDefaultsToReadOnly() {
		Model graph = new ModelBuilder().subject(MEMBER)
				.add(FEDX.REPOSITORY_NAME, "myRepo")
				.build();
		assertThat(new ResolvableRepositoryInformation(graph, MEMBER).isWritable()).isFalse();
	}
}
