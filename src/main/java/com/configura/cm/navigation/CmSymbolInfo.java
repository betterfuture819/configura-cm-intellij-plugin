package com.configura.cm.navigation;

import com.intellij.util.io.DataExternalizer;
import org.jetbrains.annotations.NotNull;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores information about a CM symbol definition found in a file.
 * Used as the value type in the CmSymbolIndex FileBasedIndex.
 */
public class CmSymbolInfo {

    private final String name;
    private final CmSymbolKind kind;
    private final int offset;

    public CmSymbolInfo(@NotNull String name, @NotNull CmSymbolKind kind, int offset) {
        this.name = name;
        this.kind = kind;
        this.offset = offset;
    }

    public @NotNull String getName() {
        return name;
    }

    public @NotNull CmSymbolKind getKind() {
        return kind;
    }

    public int getOffset() {
        return offset;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CmSymbolInfo that)) return false;
        return offset == that.offset && name.equals(that.name) && kind == that.kind;
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + kind.hashCode();
        result = 31 * result + offset;
        return result;
    }

    /**
     * Serializer/deserializer for a single CmSymbolInfo.
     */
    public static class CmSymbolInfoExternalizer implements DataExternalizer<CmSymbolInfo> {
        public static final CmSymbolInfoExternalizer INSTANCE = new CmSymbolInfoExternalizer();

        @Override
        public void save(@NotNull DataOutput out, CmSymbolInfo value) throws IOException {
            out.writeUTF(value.name);
            out.writeInt(value.kind.ordinal());
            out.writeInt(value.offset);
        }

        @Override
        public CmSymbolInfo read(@NotNull DataInput in) throws IOException {
            String name = in.readUTF();
            CmSymbolKind kind = CmSymbolKind.values()[in.readInt()];
            int offset = in.readInt();
            return new CmSymbolInfo(name, kind, offset);
        }
    }

    /**
     * Serializer/deserializer for a list of CmSymbolInfo.
     * Used as the value type in FileBasedIndex to support multiple
     * definitions with the same name in a single file.
     */
    public static class CmSymbolInfoListExternalizer implements DataExternalizer<List<CmSymbolInfo>> {
        public static final CmSymbolInfoListExternalizer INSTANCE = new CmSymbolInfoListExternalizer();
        private static final CmSymbolInfoExternalizer ITEM_EXT = CmSymbolInfoExternalizer.INSTANCE;

        @Override
        public void save(@NotNull DataOutput out, List<CmSymbolInfo> value) throws IOException {
            out.writeInt(value.size());
            for (CmSymbolInfo info : value) {
                ITEM_EXT.save(out, info);
            }
        }

        @Override
        public List<CmSymbolInfo> read(@NotNull DataInput in) throws IOException {
            int size = in.readInt();
            if (size == 0) return Collections.emptyList();
            List<CmSymbolInfo> list = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                list.add(ITEM_EXT.read(in));
            }
            return list;
        }
    }
}
