package com.ryderbelserion.chatterbox.common.loader.enums;

import com.ryderbelserion.masher.loader.enums.PlatformType;
import com.ryderbelserion.masher.loader.objects.RemoteDependency;
import com.ryderbelserion.masher.loader.objects.artifact.DefaultArtifact;
import me.lucko.jarrelocator.Relocation;
import org.jspecify.annotations.NullMarked;
import java.util.List;

@NullMarked
public enum LibraryEnum {

    paper(
            "com.ryderbelserion.fusion",
            "fusion-paper",
            "4.75.0",
            "d275833405b7102e131d8794d343d859f1dc8368f3d9cafefd36de5663aa51c0",
            "fusion-paper.jar",
            PlatformType.paper
    ),
    /*kyori(
            "com.ryderbelserion.fusion",
            "fusion-kyori",
            "4.75.0",
            "6aa4cfdf0930a53b6cc617afaaa59e4f0ff6e62a304f0d5cf2b4817d8900ce64",
            "fusion-kyori.jar",
            List.of(PlatformType.velocity, PlatformType.paper)
    ),*/
    velocity(
            "com.ryderbelserion.fusion",
            "fusion-velocity",
            "4.75.0",
            "8d601e333c19b6ec005e6e7fc1ddda15a6d74071e5478031dc0f780501b6885f",
            "fusion-velocity.jar",
            PlatformType.velocity
    );

    private final List<Relocation> relocations;
    private final RemoteDependency dependency;
    private final List<PlatformType> types;

    LibraryEnum(final String groupId,
                final String artifactId,
                final String version,
                final String checksum,
                final String artifactName,
                final List<PlatformType> types,
                final Relocation... relocations
                ) {
        this.dependency = new RemoteDependency(new DefaultArtifact(
                artifactName,
                groupId,
                "%s/%s/%s/%s-%s.jar"
                        .formatted(
                                replaceEscapes(groupId).replace(".", "/"),
                                replaceEscapes(artifactId),
                                version,
                                replaceEscapes(artifactId),
                                version
                        ),
                checksum,
                version,
                this.relocations = List.of(relocations)
        ));

        this.types = types;
    }

    LibraryEnum(final String groupId,
                final String artifactId,
                final String version,
                final String checksum,
                final String artifactName,
                final PlatformType type,
                final Relocation... relocations
    ) {
        this(groupId, artifactId, version, checksum, artifactName, List.of(type), relocations);
    }

    public String replaceEscapes(final String value) {
        return value.replace("{}", ".");
    }

    public List<Relocation> getRelocations() {
        return this.relocations;
    }

    public RemoteDependency getDependency() {
        return this.dependency;
    }

    public String getVersion() {
        return this.dependency.getVersion();
    }

    public List<PlatformType> getTypes() {
        return this.types;
    }
}