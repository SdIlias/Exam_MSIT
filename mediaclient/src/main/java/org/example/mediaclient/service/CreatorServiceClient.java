package org.example.mediaclient.service;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.example.mediaclient.dto.CreatorDto;
import org.example.mediaclient.dto.VideoDto;
import org.example.mediaclient.mapper.CreatorMapper;
import org.example.mediaclient.mapper.VideoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xproce.lab.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreatorServiceClient {

    @GrpcClient("mediaserver")
    CreatorServiceGrpc.CreatorServiceBlockingStub stub;
    @Autowired
    private CreatorMapper creatorMapper;
    @Autowired
    private VideoMapper videoMapper;

    public CreatorDto getCreator(String creatorId) {
        return creatorMapper.fromProtoToDto(stub.getCreator(CreatorIdRequest.newBuilder().setId(creatorId).build()));
    }

    public List<VideoDto> getCreatorVideos(String creatorId) {
        return stub.getCreatorVideos(CreatorIdRequest.newBuilder().setId(creatorId).build()).getVideosList().stream().map(videoMapper::fromVideoProtoToVideoDto).collect(Collectors.toList());
    }
}