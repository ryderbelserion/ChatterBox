package com.ryderbelserion.chatterbox.common.loader.enums;

import com.ryderbelserion.masher.loader.enums.PlatformType;
import com.ryderbelserion.masher.loader.objects.RemoteDependency;
import com.ryderbelserion.masher.loader.objects.artifact.DefaultArtifact;
import me.lucko.jarrelocator.Relocation;
import org.jspecify.annotations.NullMarked;
import java.util.List;

@NullMarked
public enum LibraryEnum {

    laser_paper(
            "com{}ryderbelserion{}laser",
            "laser-paper",
            "1.8.0",
            "d07ef8b618b7b8eed46bea05c27013e85426c54a65635d9d488cc8a3b7159cfb",
            "laser-paper-{version}.jar",
            PlatformType.paper
    ),
    fusion_paper(
            "com.ryderbelserion.fusion",
            "fusion-paper",
            "4.75.0",
            "d275833405b7102e131d8794d343d859f1dc8368f3d9cafefd36de5663aa51c0",
            "fusion-paper.jar",
            PlatformType.paper
    ),
    laser_velocity(
            "com{}ryderbelserion{}laser",
            "laser-velocity",
            "1.8.0",
            "af1ffcce576740cc536df00b144dcc8a037a21155309ade336474c7a76f55d79",
            "laser-velocity-{version}.jar",
            PlatformType.velocity
    ),
    fusion_velocity(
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